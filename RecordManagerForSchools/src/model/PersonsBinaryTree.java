/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author jaccc
 */
public class PersonsBinaryTree {
    
    // node static class
    private static final class Node {
        final Person person;
        Node left;
        Node right;
        Node(Person person) { this.person = person; }
    }

    private Node root;  //first person
    private int size;   //num of person stored in tree

    //
    public void insert(Person person) {
        Node added = new Node(person);
        if (root == null) {//assign first person to root
            root = added;
            size++;
            return;
        }
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);//add root
        
        while (!queue.isEmpty()) {
            Node current = queue.remove();
            if (current.left == null) { //if available add person
                current.left = added;
                size++;
                return;
            }
            queue.add(current.left);
            if (current.right == null) { //if available add person
                current.right = added;
                size++;
                return;
            }
            queue.add(current.right);
        }
    }

    //array list that will store a list of person, one level will have 3 persons in it
    public List<List<Person>> levels() {
        List<List<Person>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            
            int count = queue.size();
            List<Person> level = new ArrayList<>();
            //for loop to get node assigned the last queue value thats removed, 
            //add to left or right if not full
            for (int i = 0; i < count; i++) {
                
                Node node = queue.remove();
                level.add(node.person);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
                
            }
            result.add(level);
        }
        
        return result;
    }

    //it will be measured height depending hown many levels it has
    public int height() { 
        return levels().size(); 
    }
    public int size() { 
        return size; 
    }
    
}

    

