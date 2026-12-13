
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package storage;

/**
 *
 * @author hP
 */
public class DataValidator {

    public static boolean isNotEmpty(String Data) {
        if (Data == null || Data.equals("")) {
            return false;
        }
        return true;
    }

    public static boolean isValidPrice(double Price) {
        if (Price <= 0) {
            return false;
        }
        return true;
    }

    public static boolean isValidEmail(String Email) {
        if (Email == null || !Email.contains("@") || !Email.contains(".")) {
            return false;
        }
        return true;
    }

    public static boolean isValidID(int ID) {
        if (ID <= 0) {
            return false;
        }
        return true;
    }
}
