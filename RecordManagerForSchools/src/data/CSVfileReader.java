/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.Person;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author jaccc
 */
public class CSVfileReader {
    
    
    
   

    //CREATE AN DYNAMIC ARRAY OF PERSON, if the file doesnt exist -> error
    public List<Person> load(Path path) throws IOException {
        if (!Files.exists(path)) 
            throw new IOException("File does not exist: " + path);


        // keep and read the file, arguments are the path and the charsets is going to read
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        //if lines are blank error
        if (lines.stream().allMatch(String::isBlank)) 
            throw new IOException("The file is empty.");

        
        //declaring
        List<Person> people = new ArrayList<>();

        //check if exist firstrecord
        boolean firstRecord = true;

        //loop starts
        for (int i = 0; i < lines.size(); i++) {

            String line = lines.get(i);
            if (line.isBlank()) 
                    continue;

            //splits the row at commas, trims spaces around each value
            List<String> fields = java.util.Arrays.stream(line.split(",", -1))
                    .map(String::trim)
                    .toList();

            //if first name, first field matches name, treat it as the header
            if (firstRecord && fields.size() == 3 && fields.get(0).trim().equalsIgnoreCase("name")) {
                
                firstRecord = false;
                continue;
                
            }


            //field/data row need to be sizd of 3
            if (fields.size() != 3) 
                throw new IOException("Line " + (i + 1) + " must contain name, manager type, and department.");

            //ELSE ADD RECORD TO THE PEOPLE
            //creates a person
            try { 
                
                people.add(new Person(fields.get(0), fields.get(1), fields.get(2))); 
                
            }

            catch (IllegalArgumentException e) { 
                throw new IOException("Invalid record on line " + (i + 1) + ": " + e.getMessage()); 
            }
            firstRecord = false;
        }

        //if no person record

        if (people.isEmpty()) throw new IOException("The file contains no person records.");
        return people;
    }


    //ADDS A PERSON TO THE END OF THE FILE
    public void append(Path path, Person person) throws IOException {

        boolean needsHeader = !Files.exists(path) || Files.size(path) == 0;

        List<String> lines = new ArrayList<>();

        if (needsHeader) lines.add("name,manager type,department");

        lines.add(person.getName() + "," + person.getManagerType() + "," + person.getDepartment());

        Files.write(path, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    
}

