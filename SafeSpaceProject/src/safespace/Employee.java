/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package safespace;
import java.io.Serializable;
/**
 *
 * @author danie
 */
public class Employee implements Serializable, EmployeeInterface {
    
    private static final long serialVersionUID = 1L;

    
    private String name;
    private String jobTitle;
    private double salary;

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public double getSalary() {
        return salary;
    }
    
    @Override
    public String displayDetails() {
        return "Name: " + name
                + "\nJob Title: " + jobTitle
                + "\nAnnual Salary: €" + salary;
    }
    
}
