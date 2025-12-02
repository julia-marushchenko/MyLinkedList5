/**
 *  Java program to add, remove, and print to console elements of LinkedList
 */

package com.mylists;

import java.util.LinkedList;
import java.util.List;

/**
 * Main class
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating a LinkedList
        List<String> list = new LinkedList<>();

        // Adding elements to the list
        list.add("Egypt");
        list.add("Turkey");
        list.add("Denmark");
        list.add("Sweden");
        list.add("Poland");
        list.add("Germany");
        list.add("Spain");
        list.add("Portugal");
        list.add("Italy");

        // Printing elements of the list to console
        System.out.println(list);

        // Removing Italy from the list
        list.remove("Italy");

        // Printing elements of the list to console
        System.out.println(list);

    }
}
