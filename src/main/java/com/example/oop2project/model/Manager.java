package com.example.oop2project.model;

/**
 * Represents a manager in the application.
 * Extends User and inherits the shared email address and password
 * attributes and methods.
 *
 * @author Felix Leblanc Roy
 */
public class Manager extends User {

    /**
     * Constructs a Manager with the specified email address and password.
     * Uses the parent User constructor to initialize the credentials.
     *
     * @param pEmailAddress the manager's email address
     * @param pPassword the manager's password
     */
    public Manager(String pEmailAddress,  String pPassword) {
        super(pEmailAddress, pPassword);
    }
}
