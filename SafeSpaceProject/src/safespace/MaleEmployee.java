/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package safespace;

/**
 *
 * @author danie
 */
public class MaleEmployee extends Employee {
    
     private int employeeId;

    public MaleEmployee(int employeeId, String name,
            String jobTitle, double salary) {

        super(name, jobTitle, salary);
        this.employeeId = employeeId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    @Override
    public String displayDetails() {
        return "Employee ID: " + employeeId
                + "\n" + super.displayDetails()
                + "\nGender: Male";
    }
    
}
