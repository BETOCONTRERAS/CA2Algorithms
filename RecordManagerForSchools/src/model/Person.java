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
    
    
    
    
}
