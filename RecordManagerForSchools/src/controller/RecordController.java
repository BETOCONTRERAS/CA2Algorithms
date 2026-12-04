package controller;

import data.CSVfileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import model.Person;
import model.PersonsBinaryTree;
import model.RecordManager;
import view.ViewConsole;


public class RecordController {
    
    //runs the menu and connects the console, file reader, and record manager
    
    //decalring csvreader
    private final CSVfileReader repository = new CSVfileReader();

    //declaring console to receive input and do outputs
    private final ViewConsole view = new ViewConsole();

    
    public void run(String[] args) {
        
        // ask for path
        String fileName = args.length > 0 ? args[0] : view.ask("Please choose the CSV file path, please no quotes: ");
        
        if (fileName.isBlank()) {
            view.message("Please provide a CSV file path.");
            return;
        }

        Path filePath = Path.of(fileName);
        
        List<Person> people;
        
        
        try {
            // Read the file once and keep the loaded people in the record manager.
            people = repository.load(filePath);
            
            
            view.message("File read successfully. Loaded " + people.size() + " records.");
            
        } 
       catch (IOException e) {
            
            view.message("Could not read the file: " + e.getMessage());
            return;
        }

        RecordManager manager = new RecordManager(people);
        boolean running = true;

        // menu starts to loop til exit
        while (running) {
            view.showMenu();
            switch (view.ask("Choose an option: ")) {
                case "1":
                    view.showNames(manager.firstTwentySortedNames());
                    break;
                    
                case "2":
                    view.showPeople(manager.searchByName(view.ask("Enter the person's name: ")));
                    break;
                    
                case "3":
                    addRecord(filePath, manager);
                    break;
                    
                case "4":
                    showTree(manager);
                    break;
                    
                case "0":
                    running = false;
                    break;
                    
                default:
                    view.message("Please choose 0, 1, 2, 3, or 4");
            }
        }
        view.message("Goodbye");
    }

    //prompts to build a record, 
    private void addRecord(Path filePath, RecordManager manager) {
        try {
            Person person = new Person(view.ask("Name: "), view.ask("Manager type: "), view.ask("Department: "));

            // RecordManager rejects manager types or departments not already in the data
            var validationError = manager.add(person);
            
            if (validationError.isPresent()) {
                view.message(validationError.get());
                return;
            }

            // Keep the new record in memory and append it to the same file that was loaded
            repository.append(filePath, person);
            
            view.message("Record added to memory and saved to " + filePath);
            
        } 
        catch (IllegalArgumentException e) {
            view.message("Record not added: " + e.getMessage());
        } 
        catch (IOException e) {
            view.message("Record added in memory, but could not be saved: " + e.getMessage());
        }
    }

    //displays tree only if 20 records are kept
    private void showTree(RecordManager manager) {
        PersonsBinaryTree tree = manager.buildTree();
        if (tree.size() < 20) {
            view.message("20 records are required. Current count: " + tree.size());
            return;
        }
        view.showTree(tree);
    }
}
