package com.user;

public class User {
    private String name;
    private int id;
    private double balance;


    public User(String name, double balance) {
        this.name = name;

        this.balance = balance;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double deposit(double amount) {
        return this.balance += amount;
    }

    public boolean withdraw(double amount) {
    if(amount > this.balance){
        System.out.println("Not enought money on your balance");
        return false;
    }else{
        this.balance -= amount;
        return true;
    }
    }

}
