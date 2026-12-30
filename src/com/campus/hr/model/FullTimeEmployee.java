package com.campus.hr.model;

public class FullTimeEmployee extends Employee {

    private final double bonus;
    public FullTimeEmployee(String id, String name, double baseSalary, double bonus){
        super(id, name, baseSalary);
        this.bonus=bonus;
    }

    public double getBonus(){
        return bonus;
    }

    @Override
    public double monthlyPay(){
        return super.monthlyPay()+bonus;
    }

    @Override
    public String getRole(){
        return "Full-time";
    }

    @Override
    public String toString(){
        return super.toString() + " (Full-time)";
    }
}