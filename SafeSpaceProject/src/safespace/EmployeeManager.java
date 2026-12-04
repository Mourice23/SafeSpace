/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package safespace;
import java.util.ArrayList;
import java.io.*;
/**
 *
 * @author danie
 */
public class EmployeeManager {
    
   public static ArrayList<Employee> employees = new ArrayList<>();

    private static int nextId = 1;
    static {
    loadEmployees();
}
    public static int generateId() {
        return nextId++;
    }

    // Save employee records and the next employee ID to a file
    public static void saveEmployees() {

        try {
            FileOutputStream file = new FileOutputStream("employees.dat");
            ObjectOutputStream output = new ObjectOutputStream(file);

            output.writeObject(employees);
            output.writeInt(nextId);

            output.close();

        } catch (IOException e) {
            System.out.println("Error saving employee records.");
        }
    }

    // Load employee records and the next employee ID from a file
    public static void loadEmployees() {

        try {
            FileInputStream file = new FileInputStream("employees.dat");
            ObjectInputStream input = new ObjectInputStream(file);

            employees = (ArrayList<Employee>) input.readObject();
            nextId = input.readInt();

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("No saved employee records found.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading employee records.");
        }
    }
    
}
