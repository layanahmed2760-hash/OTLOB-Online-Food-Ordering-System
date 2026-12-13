/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package storage;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class BinaryFileManager {

   public boolean saveToBinaryFile(String filePath, Object obj) {
    try {
        ObjectOutputStream mywriting =
                new ObjectOutputStream(new FileOutputStream(filePath));

        mywriting.writeObject(obj);
        mywriting.close();

        return true;

    } catch (IOException ex) {
        ErrorHandler.fileError();
        return false;
    }
}

public boolean saveListToBinaryFile(String filePath, ArrayList<?> list) {
    return saveToBinaryFile(filePath, list);
}
    public Object readFromBinaryFile(String filePath) {
        Object result = null;

        try {
            ObjectInputStream myreader =
                    new ObjectInputStream(new FileInputStream(filePath));

            result = myreader.readObject();
            myreader.close();

        } catch (IOException ex) {
            ErrorHandler.fileError();

        } catch (ClassNotFoundException ex) {
            ErrorHandler.operationError();
        }

        return result;
    }

    public ArrayList<?> readListFromBinaryFile(String filePath) {
        ArrayList<?> list = new ArrayList<>();

        try {
            ObjectInputStream myreader =
                    new ObjectInputStream(new FileInputStream(filePath));

            list = (ArrayList<?>) myreader.readObject();
            myreader.close();

        } catch (IOException ex) {
            ErrorHandler.fileError();

        } catch (ClassNotFoundException ex) {
            ErrorHandler.operationError();
        }

        return list;
    }
}