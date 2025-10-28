README

Author: Phillip Le
Phone: 585 305 5825 
Email: ple6@u.rochester.edu 

CSC 172 Lab 5 - Hash Tables

This lab implements the UR_HashTable abstract class with a Linear Probing hash table.

Files:
- UR_HashTable.java: abstrac class for hash table.
- LinearProbing.java: Implementation of linear probing hash table.
- Main.java: Tests for map with integer keys.
- Main1.java: Tests for map with string keys.
- README: This file.

To run tests:
For map of integer keys:
    Compile: javac Main.java 
    Run: java Main
For map of String keys:
    Compile: javac Main1.java 
    Run: java Main1
Assumptions:
- For the sake of testing, removing or retrieving an item not in the map do not throw an error, but print out error message instead.
- The type of key is either String or Integer, so unsupported key types result in error
- inserts and collisions variable are number of successful insertions and number of collisions when inserting
- resize() function resize arrays' length, copy old arrays into new arrays, then put the key and value pairs from these arrays in the resized array