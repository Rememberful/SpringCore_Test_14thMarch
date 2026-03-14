package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {

    @Autowired
    DataBaseConnections dBC;

    @Autowired
    @Qualifier("scannerBean1")
    Scanner sc;

    // 1️⃣ Insert Employee
    public void insertEmployeeDetails() {

        Connection c1 = dBC.mysqlDbConnections();

        System.out.println("Enter number of employees to insert");
        int count = sc.nextInt();

        try {

            String insert =
                    "insert into employeedb.employee_details (name, salary, dept_number) values (?,?,?)";

            PreparedStatement ps = c1.prepareStatement(insert);

            for (int i = 0; i < count; i++) {

                System.out.println("Enter employee name");
                String name = sc.next();

                System.out.println("Enter salary");
                double salary = sc.nextDouble();

                System.out.println("Enter dept number");
                int dept = sc.nextInt();

                ps.setString(1, name);
                ps.setDouble(2, salary);
                ps.setInt(3, dept);

                int res = ps.executeUpdate();

                if (res > 0)
                    System.out.println("Employee inserted successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllEmployees() {

        Connection c1 = dBC.mysqlDbConnections();

        try {

            String query = "select * from employeedb.employee_details";

            PreparedStatement ps = c1.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | "
                                + rs.getString("name") + " | "
                                + rs.getDouble("salary") + " | "
                                + rs.getInt("dept_number"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void getEmployeeById() {

        Connection c1 = dBC.mysqlDbConnections();

        System.out.println("Enter employee ID");
        int id = sc.nextInt();

        try {

            String query =
                    "select * from employeedb.employee_details where id=?";

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Dept: " + rs.getInt("dept_number"));

            } else {
                System.out.println("Employee not found");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateSalaryByDept() {

        Connection c1 = dBC.mysqlDbConnections();

        System.out.println("Enter department number");
        int dept = sc.nextInt();

        System.out.println("Enter new salary");
        double salary = sc.nextDouble();

        try {

            String query =
                    "update employeedb.employee_details set salary=? where dept_number=?";

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, dept);

            int res = ps.executeUpdate();

            if (res > 0)
                System.out.println("Salary updated successfully");
            else
                System.out.println("No records found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployeeById() {

        Connection c1 = dBC.mysqlDbConnections();

        System.out.println("Enter employee ID to delete");
        int id = sc.nextInt();

        try {

            String query =
                    "delete from employeedb.employee_details where id=?";

            PreparedStatement ps = c1.prepareStatement(query);

            ps.setInt(1, id);

            int res = ps.executeUpdate();

            if (res > 0)
                System.out.println("Employee deleted successfully");
            else
                System.out.println("Employee not found");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}