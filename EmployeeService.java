package com.demo.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private static List employees = new ArrayList();

    public String processEmployee(String name, int age, String department, String salary) {

        System.out.println("Processing Employee Request");

        if(name != null){

            if(name.length()>0){

                if(age>18){

                    System.out.println(name.toUpperCase());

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

            // SQL Injection
            String query = "select * from employee where department='" + department +
                    "' and name='" + name + "'";

            stmt.executeQuery(query);

        }catch(Exception e){

            e.printStackTrace();

        }

        // Possible NullPointerException
        if(department.equalsIgnoreCase("IT")){

            result="Developer";

        }

        // Incorrect String comparison
        if(salary=="20000"){

            System.out.println("Salary matched");

        }

        List list = new ArrayList();

        for(int i=0;i<employees.size();i++){

            list.add(employees.get(i));

        }

        // Hardcoded password
        String password="Welcome@123";

        System.out.println(password);

        // Magic numbers
        int incentive = 500;

        if(age>25){

            incentive += 100;

        }

        if(age>35){

            incentive += 200;

        }

        if(age>45){

            incentive += 300;

        }

        // Empty catch block
        try{

            int x = 10/0;

        }catch(Exception ex){

        }

        return result;

    }

    public void updateEmployee(Employee employee){

        if(employee!=null){

            if(employee.getName()!=null){

                if(employee.getDepartment()!=null){

                    if(employee.getSalary()!=null){

                        if(employee.getDepartment().equals("HR")){

                            System.out.println(employee.getName());

                        }

                    }

                }

            }

        }

    }

    public void deleteEmployee(int employeeId){

        System.out.println("Deleting employee : " + employeeId);

    }

}
