/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;
/**
 *
 * @author jaccc
 */
public class Person {
    
    //attributes
    private final String name;
    private final String managerType;
    private final String department;

    //constructor
    public Person(String name, String managerType, String department) {
        this.name = requireText(name, "name");
        this.managerType = requireText(managerType, "manager type");
        this.department = requireText(department, "department");
    }
    
    //getters

    public String getName() {
        return name;
    }

    public String getManagerType() {
        return managerType;
    }

    public String getDepartment() {
        return department;
    }
    
    
    
    //method that carries label and value
    private static String requireText(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " cannot be empty");
        
        return value.trim();
    }

    
    //we have overriden tostring to display a person like it follows
    @Override 
    public String toString() {
        return name + " | Manager type: " + managerType + " | Department: " + department;
    }

    
    
    @Override 
    public boolean equals(Object other) {
        if (!(other instanceof Person)) return false;
        Person p = (Person) other;
        return name.equals(p.name) && managerType.equals(p.managerType) && department.equals(p.department);
    }

    @Override 
    public int hashCode() { 
        return Objects.hash(name, managerType, department); 
    }
    
    
    
}
