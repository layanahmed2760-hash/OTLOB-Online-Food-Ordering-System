/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author judy
 */
package ui;

import users.AuthenticationService;
import users.Customer;
import users.User;
import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterForm extends JFrame {

    private JPanel MyMainPanel;
    private JLabel Message;
    private AuthenticationService Auth;

    private JLabel IDLabel;
    private JTextField ID;

    private JLabel NameLabel;
    private JTextField Name;

    private JLabel EmailLabel;
    private JTextField Email;

    private JLabel PhoneLabel;
    private JTextField Phone;

    private JLabel PasswordLabel;
    private JPasswordField Password;

    private JButton Save;
    private JButton Back;

    public RegisterForm(AuthenticationService Auth) {

        this.Auth = Auth;

        setTitle("OTLOB - Register");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        JLabel Title = new JLabel("CREATE ACCOUNT");
        Title.setFont(new Font("Arial", Font.BOLD, 30));
        Title.setBounds(245, 50, 300, 50);
        MyMainPanel.add(Title);

        IDLabel = new JLabel("ID (Automatic):");
        IDLabel.setBounds(180, 130, 150, 30);
        MyMainPanel.add(IDLabel);

        ID = new JTextField();
        ID.setBounds(180, 160, 400, 35);
        ID.setText("" + getNextUserID());
        ID.setEditable(false);
        MyMainPanel.add(ID);

        NameLabel = new JLabel("Full Name:");
        NameLabel.setBounds(180, 205, 120, 30);
        MyMainPanel.add(NameLabel);

        Name = new JTextField();
        Name.setBounds(180, 235, 400, 35);
        MyMainPanel.add(Name);

        EmailLabel = new JLabel("Email:");
        EmailLabel.setBounds(180, 280, 120, 30);
        MyMainPanel.add(EmailLabel);

        Email = new JTextField();
        Email.setBounds(180, 310, 400, 35);
        MyMainPanel.add(Email);

        PhoneLabel = new JLabel("Phone Number:");
        PhoneLabel.setBounds(180, 355, 150, 30);
        MyMainPanel.add(PhoneLabel);

        Phone = new JTextField();
        Phone.setBounds(180, 385, 400, 35);
        MyMainPanel.add(Phone);

        PasswordLabel = new JLabel("Password:");
        PasswordLabel.setBounds(180, 430, 120, 30);
        MyMainPanel.add(PasswordLabel);

        Password = new JPasswordField();
        Password.setBounds(180, 460, 400, 35);
        MyMainPanel.add(Password);

        Save = new JButton("Register");
        Save.setBounds(180, 520, 190, 40);
        MyMainPanel.add(Save);

        Back = new JButton("Back to Login");
        Back.setBounds(390, 520, 190, 40);
        MyMainPanel.add(Back);

        Message = new JLabel("");
        Message.setBounds(180, 580, 400, 30);
        MyMainPanel.add(Message);

        add(MyMainPanel);

        Save.addActionListener(new MyHandler());
        Back.addActionListener(new MyHandler());
    }

    // Automatically generate the next user ID
    public int getNextUserID() {

        ArrayList<User> Users = User.ReadAllUsers();

        int MaxID = 0;

        if (Users != null) {

            for (int i = 0; i < Users.size(); i++) {

                if (Users.get(i).getUserId() > MaxID) {

                    MaxID = Users.get(i).getUserId();
                }
            }
        }

        return MaxID + 1;
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Save) {

                try {

                    int UserID = getNextUserID();

                    ID.setText("" + UserID);

                    Customer NewCustomer = new Customer(
                            UserID,
                            Name.getText(),
                            Email.getText(),
                            Phone.getText(),
                            new String(Password.getPassword())
                    );

                    Customer RegisteredCustomer =
                            Auth.registerCustomer(NewCustomer);

                    if (RegisteredCustomer != null) {

                        Message.setText("Registered successfully.");
                        Save.setEnabled(false);

                    } else {

                        Message.setText("Registration failed.");
                    }

                } catch (NumberFormatException Ex) {

                    Message.setText("Enter a valid ID number.");
                }

            } else if (E.getSource() == Back) {

                LoginForm Form = new LoginForm(Auth);
                Form.setVisible(true);
                setVisible(false);
            }
        }
    }
}