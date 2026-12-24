package com.campus.hr.model;


public class Payroll {
    private Employee[] staff = new Employee[10];
    private int count = 0;

    public boolean hire(Employee e) {
        if(count < 10){
            staff[count]=e;
            count++;
            return true;
        }
        else {
            return false;
        }


    }  // store e; false when full
    public int getCount(){
return  count;
    }
    public double totalPay(){
double sum = 0;
for(int i = 0 ; i < count ; i++){
    sum = sum+staff[i].monthlyPay();
        }
    return sum;
    }          // sum of monthlyPay() of the first count employees




    public void printAll(){

        for(int i = 0; i < count ; i++){
            System.out.println(staff[i] + " : " + staff[i].monthlyPay());
        }

    }            // one line each: e + " : " + e.monthlyPay()
}