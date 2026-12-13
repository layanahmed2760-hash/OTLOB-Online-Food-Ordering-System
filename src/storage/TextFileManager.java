
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package storage;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileNotFoundException;

public class TextFileManager {

    private String FileName;
    private String ErrorMessage = "";

    public TextFileManager(String FileName) {
        this.FileName = FileName;
    }
    public String getErrorMessage() {
    return ErrorMessage;
}

    // CREATE: Add a new record to the file
   public boolean Create(String Data) {

    ErrorMessage = "";

    try {
        FileWriter MyFile = new FileWriter(FileName, true);
        PrintWriter MyWriter = new PrintWriter(MyFile);

        MyWriter.println(Data);
        MyWriter.close();

        return true;

    } catch (IOException e) {

        ErrorMessage = ErrorHandler.fileError();

        return false;
    }
}

    // READ: Read all records from the file
    public Object[] Read() {
        String[] MyLines = new String[1000];
        int Count = 0;

        try {
            File MyFile = new File(FileName);
            Scanner MyReader = new Scanner(MyFile);

            while (MyReader.hasNextLine() && Count < MyLines.length) {
                MyLines[Count] = MyReader.nextLine();
                Count++;
            }

            MyReader.close();

        } catch (FileNotFoundException e) {
    return MyLines;
}

        return MyLines;
    }

    // SEARCH: Find a record using its ID
    public String Search(int ID) {
        try {
            File MyFile = new File(FileName);
            Scanner MyReader = new Scanner(MyFile);

            while (MyReader.hasNextLine()) {
                String Line = MyReader.nextLine();
                String[] Data = Tokenizer(Line, '~');

                if (Data[0] != null && Integer.parseInt(Data[0]) == ID) {
                    MyReader.close();
                    return Line;
                }
            }

            MyReader.close();
            return null;

        } catch (FileNotFoundException e) {
    return null;
} catch (NumberFormatException e) {
    return null;
}
    }

    // INSERT: Insert a record at a specific position
    public boolean Insert(int Position, String NewData) {
        try {
            File MyFile = new File(FileName);
            Scanner MyReader = new Scanner(MyFile);

            String[] MyLines = new String[1000];
            int Count = 0;

            while (MyReader.hasNextLine() && Count < MyLines.length) {
                MyLines[Count] = MyReader.nextLine();
                Count++;
            }

            MyReader.close();

            if (Position < 0 || Position > Count || Count >= MyLines.length) {
                return false;
            }

            for (int i = Count; i > Position; i--) {
                MyLines[i] = MyLines[i - 1];
            }

            MyLines[Position] = NewData;
            Count++;

            FileWriter MyFileWriter = new FileWriter(FileName);
            PrintWriter MyWriter = new PrintWriter(MyFileWriter);

            for (int i = 0; i < Count; i++) {
                MyWriter.println(MyLines[i]);
            }

            MyWriter.close();
            return true;

        } catch (IOException e) {
    return false;
}
    }

    // UPDATE: Change an existing record using its ID
    public boolean Update(int ID, String NewData) {
        try {
            File MyFile = new File(FileName);
            Scanner MyReader = new Scanner(MyFile);

            String[] MyLines = new String[1000];
            int Count = 0;
            boolean Found = false;

            while (MyReader.hasNextLine() && Count < MyLines.length) {
                String Line = MyReader.nextLine();
                String[] Data = Tokenizer(Line, '~');

                if (Data[0] != null && Integer.parseInt(Data[0]) == ID) {
                    MyLines[Count] = NewData;
                    Found = true;
                } else {
                    MyLines[Count] = Line;
                }

                Count++;
            }

            MyReader.close();

            if (Found == false) {
                return false;
            }

            FileWriter MyFileWriter = new FileWriter(FileName);
            PrintWriter MyWriter = new PrintWriter(MyFileWriter);

            for (int i = 0; i < Count; i++) {
                MyWriter.println(MyLines[i]);
            }

            MyWriter.close();
            return true;

        } catch (IOException e) {
    return false;
} catch (NumberFormatException e) {
    return false;
}
    }

    // DELETE: Remove an existing record using its ID
    public boolean Delete(int ID) {
        try {
            File MyFile = new File(FileName);
            Scanner MyReader = new Scanner(MyFile);

            String[] MyLines = new String[1000];
            int Count = 0;
            boolean Found = false;

            while (MyReader.hasNextLine() && Count < MyLines.length) {
                String Line = MyReader.nextLine();
                String[] Data = Tokenizer(Line, '~');

                if (Data[0] != null && Integer.parseInt(Data[0]) == ID) {
                    Found = true;
                } else {
                    MyLines[Count] = Line;
                    Count++;
                }
            }

            MyReader.close();

            if (Found == false) {
                return false;
            }

            FileWriter MyFileWriter = new FileWriter(FileName);
            PrintWriter MyWriter = new PrintWriter(MyFileWriter);

            for (int i = 0; i < Count; i++) {
                MyWriter.println(MyLines[i]);
            }

            MyWriter.close();
            return true;

        } catch (IOException e) {
    return false;
} catch (NumberFormatException e) {
    return false;
}
    }

    // TOKENIZER: Split a record into String elements
    public static String[] Tokenizer(String Line, char Seperator) {

        String[] MyResult = new String[20];
        String Word = "";
        int counter = 0;

        for (int i = 0; i < Line.length(); i++) {

            if (Line.charAt(i) != Seperator) {
                Word += Line.charAt(i);
            } else {
                if (counter < MyResult.length) {
                    MyResult[counter] = Word;
                    Word = "";
                    counter++;
                }
            }
        }

        if (counter < MyResult.length) {
            MyResult[counter] = Word;
        }

        return MyResult;
    }
    public static int getNextID(String FilePath) {
        Object[] Lines=new TextFileManager(FilePath).Read();
        int MaxID=0;
        for(int i=0;i<Lines.length;i++) if(Lines[i]!=null){
            try { int ID=Integer.parseInt(Tokenizer(Lines[i].toString(),'~')[0]); if(ID>MaxID) MaxID=ID; }
            catch(NumberFormatException ex) { }
        }
        return MaxID+1;
    }
}
