README

Author: Phillip Le
Partner: Jason Lee
Phone: 585 305 5825 
Email: ple6@u.rochester.edu 

CSC 172 Lab 4 - List ADT
This lab implements the URList interface with URLinkedList (required) and URArrayList (extra credit).
URLinkedList uses a doubly linked list with URNode.
URArrayList uses a dynamic array.

Files:
- URLinkedList.java: Implementation of linked list.
- URArrayList.java: Implementation of array list (extra credit).
- Main.java: Tests with main method.
- README: This file.
- 2 files taken from the lab description URList.java and URNode.java

To run tests:
Compile: javac Main.java 
Run: java Main

Assumptions:
- All methods handle null elements with throw new NullPointerException("The ______ is null");
- Exceptions are thrown for invalid indices.

Test cases cover all the methods, and some of the corner cases. I comment the corner cases so that the program runs through everything