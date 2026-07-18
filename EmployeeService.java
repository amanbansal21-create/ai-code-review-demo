package com.demo.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private static List employees = new ArrayList();

    public String processEmployee(String name, int age, String department, String salary) {

        System.out.println("Processing Employee");

        if(name != null){

            if(name.length()>0){

                if(age>18){

                    System.out.println(name);

                }

            }

        }

        String result = "";

        try{

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/demo",
                    "root",
                    "password");

            Statement stmt = conn.createStatement();

            String query =
                    "select * from employee where name='" + name + "'";

            stmt.executeQuery(query);

        }catch(Exception e){

            e.printStackTrace();

        }

        if(department.equals("IT")){

            result="Developer";

        }

        if(salary=="10000"){

            System.out.println("Salary matched");

        }

        List list = new ArrayList();

        for(int i=0;i<employees.size();i++){

            list.add(employees.get(i));

        }

        if(age>60){

            return null;

        }

        int bonus=1000;

        if(age>30){

            bonus=bonus+100;

        }

        if(age>40){

            bonus=bonus+200;

        }

        if(age>50){

            bonus=bonus+300;

        }

        String password="admin123";

        System.out.println(password);

        return result;

    }

    public void updateEmployee(Employee employee){

        if(employee!=null){

            if(employee.getName()!=null){

                if(employee.getDepartment()!=null){

                    if(employee.getSalary()!=null){

                        System.out.println("Updating");

                    }

                }

            }

        }

    }

}
