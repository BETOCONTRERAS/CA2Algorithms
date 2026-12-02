/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Person;
import model.PersonsBinaryTree;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author jaccc
 */
public class ViewConsole {
    
    /**CODE FOR THE CONSOLE**/
    
    //DECLARE SCANNER
    private final Scanner scanner = new Scanner(System.in);
    
    //METHOD TO ASK FOR INPUT
    public String ask(String prompt) { 
        System.out.print(prompt); return scanner.nextLine().trim(); 
    }

    //METHOD TO PRINT A MESSAGE
    public void message(String message) { 
        System.out.println(message); 
    }
    
    //MENU
    public void showMenu() {
        System.out.println("\nSchool Project Manager");
        System.out.println("1. Sort names (first 20)");
        System.out.println("2. Search by name");
        System.out.println("3. Add a record");
        System.out.println("4. Build and display binary tree");
        System.out.println("0. Exit");
    }

    //METHOD TO SHOW NAMES
     public void showPeople(List<Person> people) {
        if (people.isEmpty()) { 
            
            message("No matching records."); 
            return; 
        }
        people.forEach(System.out::println);
    }
     
     //METHOD TO SHOW NAMES
   public void showNames(List<Person> people) {
        if (people.isEmpty()) {
            
            message("No records to display."); 
            return; 
        }
        people.forEach(person -> System.out.println(person.getName()));
    }
     
     
    
    //METHOD TO DISPLAY THE TREE
     public void showTree(PersonsBinaryTree tree) {
         
        int levelNumber = 1;
        for (List<Person> level : tree.levels()) {
            
            System.out.println("Level " + levelNumber++ + ":");
            level.forEach(person -> System.out.println("  " + person));
        }
        System.out.println("Tree height (levels): " + tree.height());
        System.out.println("Total nodes: " + tree.size());
    }
     
}
