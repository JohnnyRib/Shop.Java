/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Joao Henrique
 */
public class Employee extends Person implements Logable {

    private int employeeld;
    private String password;

    final int EMPLOYEE_ID = 123;
    final String PASSWORD = "test";

    public Employee(String name) {
        super(name);
    }

    @Override
    public boolean login(int employeeld, String password) {
        this.employeeld = employeeld;
        this.password = password;
        return this.employeeld == this.EMPLOYEE_ID && this.password.equals(this.PASSWORD);
    }

}