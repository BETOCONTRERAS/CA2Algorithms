/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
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
    
    
    //recursive method to display the sorted names
    
    public List<Person> firstTwentySortedNames() {
        
        List<Person> sorted = new ArrayList<>(people);
        
        quickSortByName(sorted, 0, sorted.size() - 1);
        //returns a immutable copy starting from index zero until the size of the records is finished or until 20 records
        
        return List.copyOf(sorted.subList(0, Math.min(20, sorted.size())));
        
    }   
    

    //quick sort method
private void quickSortByName(List<Person> records, int low, int high) {
    int left = low;
    int right = high;
    String pivot = records.get(low + (high - low) / 2).getName();

    while (left <= right) {
        while (records.get(left).getName().compareToIgnoreCase(pivot) < 0) left++;
        while (records.get(right).getName().compareToIgnoreCase(pivot) > 0) right--;

        if (left <= right) {
            Person temporary = records.get(left);
            records.set(left, records.get(right));
            records.set(right, temporary);
            left++;
            right--;
        }
    }

    if (low < right) quickSortByName(records, low, right);
    if (left < high) quickSortByName(records, left, high);
}


    //breadth first search method, checks by levels
      public List<Person> searchByName(String name) {
    String query = name.trim();
    List<Person> matches = new ArrayList<>();

    for (List<Person> level : buildTree().levels()) {
        for (Person person : level) {
            if (person.getName().equalsIgnoreCase(query)) {
                matches.add(person);
            }
        }
    }

    return List.copyOf(matches);
    }
      
      
      //manager type is checked here, sorry ai helped me here :(
      
    public Optional<String> add(Person person) {
        if (!containsIgnoreCase(validManagerTypes(), person.getManagerType()))
            return Optional.of("Unknown manager type. Allowed values: " + String.join(", ", validManagerTypes()));
        if (!containsIgnoreCase(validDepartments(), person.getDepartment()))
            return Optional.of("Unknown department. Allowed values: " + String.join(", ", validDepartments()));
        people.add(person);
        return Optional.empty();
    }

    
    private boolean containsIgnoreCase(List<String> values, String target) {
        return values.stream().anyMatch(value -> value.equalsIgnoreCase(target));
    }

    
    //declaring binary tree
    public PersonsBinaryTree buildTree() {
        PersonsBinaryTree tree = new PersonsBinaryTree();
        for (Person person : people) tree.insert(person);
        return tree;
    }
    
    
}
