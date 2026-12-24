package com.campus.hr.model;

public class PartTimeEmployee extends Employee{

    private final int hours;
    private final double hourlyRate;
    PartTimeEmployee(String id, String name, int hours, double hourlyRate){
        super(id, name, 0);
        this.hours = hours;
        this.hourlyRate = hourlyRate;

    }
    public double getHours(){
        return getHours();
    }

    public double getHourlyRate(){
        return getHourlyRate();
    }

}