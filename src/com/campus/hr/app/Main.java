package com.campus.hr.app;

import com.campus.hr.intern.Intern;
import com.campus.hr.model.Employee;
import com.campus.hr.model.FullTimeEmployee;
import com.campus.hr.model.PartTimeEmployee;
import com.campus.hr.model.Payroll;

public class Main {
    public static void main(String[] args) {
        // Employee e = new Employee("E00", "Mana", 25000);
        // System.out.println(e + " : " + e.monthlyPay());
        // TODO Task 6
        Payroll payroll = new Payroll();
        payroll.hire(new FullTimeEmployee("E01", "Somchai", 30000, 5000));
        payroll.hire(new PartTimeEmployee("E02", "Suda", 80, 150));
        payroll.hire(new Intern("E03", "Krit", 9000, 20));

        payroll.printAll();
        System.out.println("Staff: " + payroll.getCount());
        System.out.println("Total pay: " + payroll.totalPay());

        Employee x = new FullTimeEmployee("E04", "Nida", 20000, 1000);
        System.out.println("Upcast: " + x.getRole() + " " + x.monthlyPay());
    }
}
