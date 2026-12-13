/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;


/**
 *
 * @author judy
 */


import users.AuthenticationService;
import users.Customer;
import users.Administrator;
import users.Cashier;
import users.RestaurantManager;
import orders.ShoppingCart;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {

    private JPanel MyMainPanel;
    private JLabel Message;
    private AuthenticationService Auth;

    private JLabel EmailLabel;
    private JTextField Email;

    private JLabel PasswordLabel;
    private JPasswordField Password;

    private JButton CustomerLogin;
    private JButton EmployeeLogin;
    private JButton Register;

    public LoginForm() {
        this(new AuthenticationService());
    }

    public LoginForm(AuthenticationService Auth) {

        this.Auth = Auth;

        setTitle("OTLOB - Login");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        JLabel Title = new JLabel("OTLOB LOGIN");
        Title.setFont(new Font("Arial", Font.BOLD, 30));
        Title.setBounds(270, 70, 250, 50);
        MyMainPanel.add(Title);

        EmailLabel = new JLabel("Email:");
        EmailLabel.setBounds(180, 180, 120, 30);
        MyMainPanel.add(EmailLabel);

        Email = new JTextField();
        Email.setBounds(180, 215, 400, 35);
        MyMainPanel.add(Email);

        PasswordLabel = new JLabel("Password:");
        PasswordLabel.setBounds(180, 280, 120, 30);
        MyMainPanel.add(PasswordLabel);

        Password = new JPasswordField();
        Password.setBounds(180, 315, 400, 35);
        MyMainPanel.add(Password);

        CustomerLogin = new JButton("Customer Login");
        CustomerLogin.setBounds(180, 390, 190, 40);
        MyMainPanel.add(CustomerLogin);

        EmployeeLogin = new JButton("Employee Login");
        EmployeeLogin.setBounds(390, 390, 190, 40);
        MyMainPanel.add(EmployeeLogin);

        Register = new JButton("Register");
        Register.setBounds(285, 455, 190, 40);
        MyMainPanel.add(Register);

        Message = new JLabel("");
        Message.setBounds(180, 520, 400, 30);
        MyMainPanel.add(Message);

        add(MyMainPanel);

        CustomerLogin.addActionListener(new MyHandler());
        EmployeeLogin.addActionListener(new MyHandler());
        Register.addActionListener(new MyHandler());
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            String EmailAddress = Email.getText();
            String UserPassword =
                    new String(Password.getPassword());

            if (E.getSource() == CustomerLogin) {

                if (Auth.login(EmailAddress, UserPassword)) {

                    if (Auth.getCurrentUser() instanceof Customer) {

                        Customer CurrentCustomer =
                                (Customer) Auth.getCurrentUser();

                        ShoppingCart CurrentCart =
                                new ShoppingCart(
                                        CurrentCustomer.getUserId());

                        CurrentCustomer.restoreCart(CurrentCart);

                        CustomerForm Form = new CustomerForm(
                                Auth, CurrentCustomer, CurrentCart, null);

                        Form.setVisible(true);
                        setVisible(false);

                    } else {

                        Auth.logout();
                        Message.setText("Invalid customer login.");
                    }

                } else {

                    Message.setText("Invalid email or password.");
                }
            }

            else if (E.getSource() == EmployeeLogin) {

                if (Auth.login(EmailAddress, UserPassword)) {

                    if (Auth.getCurrentUser() instanceof Administrator) {

                        AdminForm Form = new AdminForm(Auth);
                        Form.setVisible(true);
                        setVisible(false);

                    }

                    else if (Auth.getCurrentUser() instanceof Cashier) {

                        CashierForm Form = new CashierForm(Auth);
                        Form.setVisible(true);
                        setVisible(false);

                    }

                    else if (Auth.getCurrentUser()
                            instanceof RestaurantManager) {

                        RestaurantManagerForm Form =
                                new RestaurantManagerForm(Auth);

                        Form.setVisible(true);
                        setVisible(false);

                    }

                    else {

                        Auth.logout();
                        Message.setText("Invalid employee login.");
                    }

                } else {

                    Message.setText("Invalid email or password.");
                }
            }

            else if (E.getSource() == Register) {

                RegisterForm Form = new RegisterForm(Auth);
                Form.setVisible(true);
                setVisible(false);
            }
        }
    }
}


