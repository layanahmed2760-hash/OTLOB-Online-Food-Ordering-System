/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package ui;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import orders.ShoppingCart;
import orders.Order;

public class ShoppingCartForm extends JFrame {

    public JPanel MyMainPanel;

    public JLabel Title;
    public JLabel ItemCount;
    public JLabel Items;
    public JLabel Subtotal;
    public JLabel Message;

    public JButton Update;
    public JButton Clear;
    public JButton Proceed;
    public JButton Close;

    private ShoppingCart CurrentCart;
    private CustomerForm CustomerDashboard;

    public ShoppingCartForm(ShoppingCart CurrentCart) {

        this.CurrentCart = CurrentCart;

        setTitle("OTLOB - Shopping Cart");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.white);

        Title = new JLabel("MY SHOPPING CART");
        Title.setBounds(20, 15, 700, 30);
        MyMainPanel.add(Title);

        ItemCount = new JLabel();
        ItemCount.setBounds(20, 55, 700, 30);
        MyMainPanel.add(ItemCount);

        Items = new JLabel();
        Items.setBounds(20, 95, 700, 200);
        MyMainPanel.add(Items);

        Subtotal = new JLabel();
        Subtotal.setBounds(20, 305, 700, 30);
        MyMainPanel.add(Subtotal);

        Update = new JButton("Update Cart");
        Update.setBounds(20, 350, 700, 30);
        MyMainPanel.add(Update);
        Update.addActionListener(new MyHandler());

        Clear = new JButton("Clear Cart");
        Clear.setBounds(20, 390, 700, 30);
        MyMainPanel.add(Clear);
        Clear.addActionListener(new MyHandler());

        Proceed = new JButton("Proceed to Order");
        Proceed.setBounds(20, 430, 700, 30);
        MyMainPanel.add(Proceed);
        Proceed.addActionListener(new MyHandler());

        Close = new JButton("Back");
        Close.setBounds(20, 470, 700, 30);
        MyMainPanel.add(Close);
        Close.addActionListener(new MyHandler());

        Message = new JLabel("");
        Message.setBounds(20, 520, 700, 30);
        MyMainPanel.add(Message);

        this.add(MyMainPanel, BorderLayout.CENTER);

        UpdateCartInformation();
    }

    public ShoppingCartForm(ShoppingCart CurrentCart,
                            CustomerForm CustomerDashboard) {

        this(CurrentCart);
        this.CustomerDashboard = CustomerDashboard;
    }

    public void setLastOrder(Order LastOrder) {

        if (CustomerDashboard != null) {

            CustomerDashboard.setLastOrder(LastOrder);
        }
    }

    private ShoppingCartForm getCartForm() {

        return this;
    }

    public void UpdateCartInformation() {

        ItemCount.setText(
            "Number of different items: " + CurrentCart.getItemCount()
        );

        String CartItems = "<html>";

        for (int i = 0; i < CurrentCart.getItemCount(); i++) {

            CartItems += CurrentCart.getItem(i).getItemName()
                    + " - Quantity: "
                    + CurrentCart.getQuantity(i)
                    + "<br>";
        }

        if (CurrentCart.getItemCount() == 0) {

            CartItems += "Your cart is empty.";
        }

        CartItems += "</html>";

        Items.setText(CartItems);

        Subtotal.setText(
            "Subtotal: " + CurrentCart.calculateSubtotal()
        );
    }

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(Update)) {

                UpdateCartInformation();

                if (CurrentCart.saveCart()) {

                    Message.setText("Cart updated successfully.");

                } else {

                    Message.setText("Cart could not be saved.");
                }
            }

            else if (e.getSource().equals(Clear)) {

                CurrentCart.clearCart();
                UpdateCartInformation();

                if (CurrentCart.saveCart()) {

                    Message.setText("Your cart has been cleared.");

                } else {

                    Message.setText("Cleared cart could not be saved.");
                }
            }

            else if (e.getSource().equals(Proceed)) {

                if (CurrentCart.getItemCount() == 0) {

                    Message.setText("Your cart is empty.");

                } else {

                    OrderForm Form = new OrderForm(
                            CurrentCart, getCartForm());

                    Form.setVisible(true);
                    setVisible(false);
                }
            }

            else if (e.getSource().equals(Close)) {

                if (CurrentCart.saveCart()) {

                    if (CustomerDashboard != null) {

                        CustomerDashboard.setVisible(true);
                        setVisible(false);

                    } else {

                        Message.setText("Dashboard is not connected.");
                    }

                } else {

                    Message.setText("Cart could not be saved.");
                }
            }
        }
    }
}
