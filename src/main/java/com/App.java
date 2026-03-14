package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(DataBaseConnections.class);

        EmployeeDataBaseOperations operation =
                context.getBean(EmployeeDataBaseOperations.class);

        Scanner sc = context.getBean("scannerBean1", Scanner.class);

        while (true) {

            System.out.println("1. Insert Employee");
            System.out.println("2. Get All Employees");
            System.out.println("3. Get Employee By ID");
            System.out.println("4. Update Salary By Dept Number");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    operation.insertEmployeeDetails();
                    break;

                case 2:
                    operation.getAllEmployees();
                    break;

                case 3:
                    operation.getEmployeeById();
                    break;

                case 4:
                    operation.updateSalaryByDept();
                    break;

                case 5:
                    operation.deleteEmployeeById();
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}