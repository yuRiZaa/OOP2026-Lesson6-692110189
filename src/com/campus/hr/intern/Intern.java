package com.campus.hr.intern;

import com.campus.hr.model.Employee;

public class Intern extends Employee {
    private final int daysWorked;

    public Intern(String id, String name, double monthlyAllowance, int daysWorked) {
        super(id, name, monthlyAllowance);
        this.daysWorked = daysWorked;
    }

    @Override
    public double monthlyPay() {
        return roundBaht(getBaseSalary() / 22 * daysWorked);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public String toString() {
        return super.toString() + " (Intern)";
    }
}
