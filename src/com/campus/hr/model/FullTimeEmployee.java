package com.campus.hr.model;

public class FullTimeEmployee extends Employee {

    private final double bonus;
    FullTimeEmployee(String id, String name, double baseSalary, double bonus){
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
}