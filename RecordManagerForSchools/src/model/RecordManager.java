/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 *
 * @author jaccc
 */
public class RecordManager {
    
    //attributes -> will manage all the a arraylist of people
   
     private List<Person> people;
     
     //constructor 
     public RecordManager(List<Person> people) { 
         this.people = new ArrayList<>(people); 
     }
     
     //checks all the manager types in the file,setting it as the only possible values for future records
     public List<String> validManagerTypes() {
        Set<String> values = new LinkedHashSet<>();
        
        for (Person person : people) values.add(person.getManagerType());
        return List.copyOf(values);
    }
     
    //checks all the departments in the file,setting it as the only possible values for future records 
    public List<String> validDepartments() {
        Set<String> values = new LinkedHashSet<>();
        
        for (Person person : people) values.add(person.getDepartment());
        return List.copyOf(values);
    }
    
    
}
