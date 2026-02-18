/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import Vista.Payable;
/**
 *
 * @author Joao Henrique
 */
public class Client extends Person implements Payable {

    private int memberld;
    private Amount balance;
    final int MEMBER_ID = 456;
    final double BALANCE = 50.00;

    public Client(String name) {
        super(name);
    }

    public double getBALANCE() {
        return BALANCE;
    }
    
    @Override
    public boolean pay(Amount amount) {
        this.balance = amount;
        return (BALANCE - this.balance.getValue()) >= 0;
    }
}