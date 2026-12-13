/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package storage;

/**
 *
 * @author hP
 */
public class ErrorHandler {

    public static String fileError() {
        return "Error: Could not access the file!";
    }

    public static String inputError() {
        return "Error: Invalid input! Please try again.";
    }

    public static String idError() {
        return "Error: ID not found!";
    }

    public static String operationError() {
        return "Error: Operation failed!";
    }

    public static String successMessage() {
        return "Operation completed successfully!";
    }
}
 