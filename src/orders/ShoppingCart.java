/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author hP
 */

package orders;

import Restaurant.FoodItem;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import storage.ErrorHandler;
import storage.TextFileManager;

public class ShoppingCart {

    private int cartId;
    private ArrayList<FoodItem> items;
    private ArrayList<Integer> quantities;

    private String FileName = "src/TextFiles/ShoppingCart.txt";
    // Default Constructor
    public ShoppingCart() {
        cartId = 0;
        items = new ArrayList<FoodItem>();
        quantities = new ArrayList<Integer>();
    }

    // Parameterized Constructor
    public ShoppingCart(int cartId) {
        this.cartId = cartId;
        items = new ArrayList<FoodItem>();
        quantities = new ArrayList<Integer>();
    }

    // Getters and Setters
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getItemCount() {
        return items.size();
    }

    public FoodItem getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }

        return null;
    }

    public int getQuantity(int index) {
        if (index >= 0 && index < quantities.size()) {
            return quantities.get(index);
        }

        return 0;
    }

    // Add Item
    public boolean addItem(FoodItem item) {
        if (item == null || !item.isAvailable()) {
            ErrorHandler.inputError();
            return false;
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getItemId() == item.getItemId()) {
                quantities.set(i, quantities.get(i) + 1);
                return true;
            }
        }

        items.add(item);
        quantities.add(1);

        return true;
    }

    // Remove Item
    public boolean removeItem(int itemId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getItemId() == itemId) {
                items.remove(i);
                quantities.remove(i);
                return true;
            }
        }

        ErrorHandler.idError();
        return false;
    }

    // Calculate Subtotal
    public double calculateSubtotal() {
        double Subtotal = 0;

        for (int i = 0; i < items.size(); i++) {
            Subtotal += items.get(i).getPrice() * quantities.get(i);
        }

        return Subtotal;
    }

    // Clear Cart
    public void clearCart() {
        items.clear();
        quantities.clear();
    }

    // Prepare Cart Data
    private String cartData() {
        String Data = "CART~" + cartId;

        for (int i = 0; i < items.size(); i++) {
            Data += "\nITEM~"
                    + items.get(i).getItemId() + "~"
                    + items.get(i).getItemName() + "~"
                    + items.get(i).getDescription() + "~"
                    + items.get(i).getPrice() + "~"
                    + items.get(i).isAvailable() + "~"
                    + quantities.get(i);
        }

        return Data;
    }

    // Save Cart
    public boolean saveCart() {
        if (cartId <= 0) {
            ErrorHandler.inputError();
            return false;
        }

        String[] MyBlocks = ReadOrderBlocks();
        String[] NewBlocks = new String[1000];

        int Count = 0;
        boolean Found = false;

        for (int i = 0; i < MyBlocks.length; i++) {
            if (MyBlocks[i] != null) {
                String[] Parts =
                        TextFileManager.Tokenizer(
                                MyBlocks[i].substring(0,
                                MyBlocks[i].indexOf('\n') == -1
                                ? MyBlocks[i].length()
                                : MyBlocks[i].indexOf('\n')), '~');

                if (Parts.length > 1 && Parts[1] != null
                        && Integer.parseInt(Parts[1]) == cartId) {

                    NewBlocks[Count] = cartData();
                    Found = true;
                } else {
                    NewBlocks[Count] = MyBlocks[i];
                }

                Count++;
            }
        }

        if (!Found) {
            if (Count >= NewBlocks.length) {
                ErrorHandler.operationError();
                return false;
            }

            NewBlocks[Count] = cartData();
            Count++;
        }

        return RewriteOrders(NewBlocks);
    }

    // Read All Cart Blocks
    private String[] ReadOrderBlocks() {
        String[] MyBlocks = new String[1000];
        int Count = 0;
        String Block = "";

        try {
            File MyFile = new File(FileName);

            if (!MyFile.exists()) {
                return MyBlocks;
            }

            Scanner MyReader = new Scanner(MyFile);

            while (MyReader.hasNextLine()) {
                String Line = MyReader.nextLine();

                if (Line.equals("")) {
                    if (!Block.equals("") && Count < MyBlocks.length) {
                        MyBlocks[Count] = Block;
                        Count++;
                        Block = "";
                    }
                } else {
                    if (Block.equals("")) {
                        Block = Line;
                    } else {
                        Block += "\n" + Line;
                    }
                }
            }

            if (!Block.equals("") && Count < MyBlocks.length) {
                MyBlocks[Count] = Block;
            }

            MyReader.close();
        }
        catch (Exception e) {
            ErrorHandler.fileError();
        }

        return MyBlocks;
    }

    // Rewrite All Cart Blocks
    private boolean RewriteOrders(String[] Data) {
        try {
            FileWriter MyWriter = new FileWriter(FileName);
            PrintWriter MyPrinter = new PrintWriter(MyWriter);

            for (int i = 0; i < Data.length; i++) {
                if (Data[i] != null) {
                    MyPrinter.println(Data[i]);
                    MyPrinter.println();
                }
            }

            MyPrinter.close();
            return true;
        }
        catch (Exception e) {
            ErrorHandler.fileError();
            return false;
        }
    }

    // Restore Cart
    public boolean restoreCart() {
        String[] MyBlocks = ReadOrderBlocks();

        for (int i = 0; i < MyBlocks.length; i++) {
            if (MyBlocks[i] != null) {
                Scanner MyReader = new Scanner(MyBlocks[i]);

                if (MyReader.hasNextLine()) {
                    String Header = MyReader.nextLine();

                    String[] HeaderParts =
                            TextFileManager.Tokenizer(Header, '~');

                    if (HeaderParts.length > 1
                            && HeaderParts[1] != null
                            && Integer.parseInt(HeaderParts[1]) == cartId) {

                        clearCart();

                        while (MyReader.hasNextLine()) {
                            String Line = MyReader.nextLine();

                            String[] Parts =
                                    TextFileManager.Tokenizer(Line, '~');

                            if (Parts.length >= 7
                                    && Parts[0].equals("ITEM")) {

                                int ID = Integer.parseInt(Parts[1]);
                                String Name = Parts[2];
                                String Description = Parts[3];
                                double Price = Double.parseDouble(Parts[4]);
                                boolean Available =
                                        Boolean.parseBoolean(Parts[5]);
                                int Quantity = Integer.parseInt(Parts[6]);

                                FoodItem MyItem = new FoodItem(
                                        ID, Name, Description,
                                        Price, Available);

                                items.add(MyItem);
                                quantities.add(Quantity);
                            }
                        }

                        MyReader.close();
                        return true;
                    }
                }

                MyReader.close();
            }
        }

        ErrorHandler.idError();
        return false;
    }
}
