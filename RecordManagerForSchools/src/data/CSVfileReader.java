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

            List<String> fields;

            try { 
                fields = parseCsvLine(line); 
            }
            catch (IllegalArgumentException e) { //if line doesnt match csv pattern throw error and output the message 
                throw new IOException("Invalid CSV on line " + (i + 1) + ": " + e.getMessage()); 
            }

            //first record not valid if
            if (firstRecord && fields.size() == 3 && fields.get(0).trim().equalsIgnoreCase("name")) {
                firstRecord = false;
                continue;
            }


            //fields need to be sizd of 3
            if (fields.size() != 3) 
                throw new IOException("Line " + (i + 1) + " must contain name, manager type, and department.");

            //ELSE ADD RECORD TO THE PEOPLE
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


    //
    public void append(Path path, Person person) throws IOException {

        boolean needsHeader = !Files.exists(path) || Files.size(path) == 0;

        List<String> lines = new ArrayList<>();

        if (needsHeader) lines.add("name,manager type,department");

        lines.add(csv(person.getName()) + "," + csv(person.getManagerType()) + "," + csv(person.getDepartment()));

        Files.write(path, lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }


    private String csv(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }


    private List<String> parseCsvLine(String line) {

        List<String> fields = new ArrayList<>();

        StringBuilder field = new StringBuilder();

        boolean quoted = false;

        for (int i = 0; i < line.length(); i++) {

            char c = line.charAt(i);
            if (quoted && c == '"' && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                field.append('"'); i++;
            } 
            else if (c == '"') {
                quoted = !quoted;
            } 
            else if (c == ',' && !quoted) {
                fields.add(field.toString().trim()); field.setLength(0);
            } 
            else field.append(c);
        }

        if (quoted) 
            throw new IllegalArgumentException("unclosed quote");
        
        fields.add(field.toString().trim());
        
        return fields;
    }
}

