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
    
    
    private static final class Node {
        final Person person;
        Node left;
        Node right;
        Node(Person person) { this.person = person; }
    }

    private Node root;
    private int size;

    public void insert(Person person) {
        Node added = new Node(person);
        if (root == null) {
            root = added;
            size++;
            return;
        }
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node current = queue.remove();
            if (current.left == null) {
                current.left = added;
                size++;
                return;
            }
            queue.add(current.left);
            if (current.right == null) {
                current.right = added;
                size++;
                return;
            }
            queue.add(current.right);
        }
    }

    public List<List<Person>> levels() {
        List<List<Person>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int count = queue.size();
            List<Person> level = new ArrayList<>();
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

    /** Height is measured in levels: empty tree is 0, a one-node tree is 1. */
    public int height() { return levels().size(); }
    public int size() { return size; }
    
}

    

