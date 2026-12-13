/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author judy
 */

import users.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminForm extends JFrame {

    private AuthenticationService Auth;
    private Administrator Admin;

    private JTextField UserID;
    private JTextField EmployeeID;
    private JTextField FullName;
    private JTextField Email;
    private JTextField Phone;
    private JTextField RemoveID;

    private JPasswordField Password;

    private JComboBox<String> Role;

    private JTextArea Display;
    private JLabel Message;

    private JButton Add;
    private JButton View;
    private JButton Remove;
    private JButton Logout;

    public AdminForm(AuthenticationService Auth) {

        this.Auth = Auth;
        Admin = (Administrator) Auth.getCurrentUser();

        setTitle("OTLOB - Admin Dashboard");
        setSize(850, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        JLabel Title = new JLabel("ADMIN DASHBOARD");
        Title.setFont(new Font("Arial", Font.BOLD, 25));
        Title.setBounds(300, 20, 300, 40);
        MyMainPanel.add(Title);

        JLabel AddTitle = new JLabel("Add New Employee");
        AddTitle.setFont(new Font("Arial", Font.BOLD, 18));
        AddTitle.setBounds(40, 80, 250, 30);
        MyMainPanel.add(AddTitle);

        JLabel IDLabel = new JLabel("User ID:");
        IDLabel.setBounds(40, 125, 100, 25);
        MyMainPanel.add(IDLabel);

        UserID = new JTextField();
        UserID.setBounds(150, 125, 220, 25);
        MyMainPanel.add(UserID);

        JLabel EmployeeLabel = new JLabel("Employee ID:");
        EmployeeLabel.setBounds(40, 165, 100, 25);
        MyMainPanel.add(EmployeeLabel);

        EmployeeID = new JTextField();
        EmployeeID.setBounds(150, 165, 220, 25);
        MyMainPanel.add(EmployeeID);

        JLabel NameLabel = new JLabel("Full Name:");
        NameLabel.setBounds(40, 205, 100, 25);
        MyMainPanel.add(NameLabel);

        FullName = new JTextField();
        FullName.setBounds(150, 205, 220, 25);
        MyMainPanel.add(FullName);

        JLabel EmailLabel = new JLabel("Email:");
        EmailLabel.setBounds(40, 245, 100, 25);
        MyMainPanel.add(EmailLabel);

        Email = new JTextField();
        Email.setBounds(150, 245, 220, 25);
        MyMainPanel.add(Email);

        JLabel PhoneLabel = new JLabel("Phone:");
        PhoneLabel.setBounds(40, 285, 100, 25);
        MyMainPanel.add(PhoneLabel);

        Phone = new JTextField();
        Phone.setBounds(150, 285, 220, 25);
        MyMainPanel.add(Phone);

        JLabel PasswordLabel = new JLabel("Password:");
        PasswordLabel.setBounds(40, 325, 100, 25);
        MyMainPanel.add(PasswordLabel);

        Password = new JPasswordField();
        Password.setBounds(150, 325, 220, 25);
        MyMainPanel.add(Password);

        JLabel RoleLabel = new JLabel("Employee Role:");
        RoleLabel.setBounds(40, 365, 110, 25);
        MyMainPanel.add(RoleLabel);

        String[] Roles = {
            "ADMINISTRATOR",
            "CASHIER",
            "RESTAURANT_MANAGER"
        };

        Role = new JComboBox<>(Roles);
        Role.setBounds(150, 365, 220, 25);
        MyMainPanel.add(Role);

        Add = new JButton("Add Employee");
        Add.setBounds(150, 410, 220, 35);
        MyMainPanel.add(Add);

        JLabel RemoveTitle = new JLabel("Remove Employee");
        RemoveTitle.setFont(new Font("Arial", Font.BOLD, 18));
        RemoveTitle.setBounds(40, 475, 250, 30);
        MyMainPanel.add(RemoveTitle);

        JLabel RemoveLabel = new JLabel("Employee ID:");
        RemoveLabel.setBounds(40, 515, 100, 25);
        MyMainPanel.add(RemoveLabel);

        RemoveID = new JTextField();
        RemoveID.setBounds(150, 515, 220, 25);
        MyMainPanel.add(RemoveID);

        Remove = new JButton("Remove Employee");
        Remove.setBounds(150, 550, 220, 35);
        MyMainPanel.add(Remove);

        View = new JButton("View All Users");
        View.setBounds(450, 100, 300, 40);
        MyMainPanel.add(View);

        Display = new JTextArea();
        Display.setEditable(false);

        JScrollPane Scroll = new JScrollPane(Display);
        Scroll.setBounds(450, 155, 350, 380);
        MyMainPanel.add(Scroll);

        Logout = new JButton("Logout");
        Logout.setBounds(450, 570, 300, 40);
        MyMainPanel.add(Logout);

        Message = new JLabel("");
        Message.setBounds(40, 620, 760, 30);
        MyMainPanel.add(Message);

        add(MyMainPanel);

        Add.addActionListener(new MyHandler());
        View.addActionListener(new MyHandler());
        Remove.addActionListener(new MyHandler());
        Logout.addActionListener(new MyHandler());
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Add) {

                try {

                    int ID = Integer.parseInt(UserID.getText());
                    int EmpID = Integer.parseInt(EmployeeID.getText());

                    String Name = FullName.getText();
                    String EmailAddress = Email.getText();
                    String PhoneNumber = Phone.getText();
                    String UserPassword =
                            new String(Password.getPassword());

                    String SelectedRole =
                            Role.getSelectedItem().toString();

                    Employee NewEmployee;

                    if (SelectedRole.equals("ADMINISTRATOR")) {

                        NewEmployee = new Administrator(
                                ID, Name, EmailAddress,
                                PhoneNumber, UserPassword, EmpID);

                    } else if (SelectedRole.equals("CASHIER")) {

                        NewEmployee = new Cashier(
                                ID, Name, EmailAddress,
                                PhoneNumber, UserPassword, EmpID);

                    } else {

                        NewEmployee = new RestaurantManager(
                                ID, Name, EmailAddress,
                                PhoneNumber, UserPassword, EmpID);
                    }

                    if (Admin.addEmployee(NewEmployee)) {

                        Message.setText("Employee added successfully.");

                        UserID.setText("");
                        EmployeeID.setText("");
                        FullName.setText("");
                        Email.setText("");
                        Phone.setText("");
                        Password.setText("");

                    } else {

                        Message.setText(
                                "Could not add employee. Check the information.");
                    }

                } catch (NumberFormatException Ex) {

                    Message.setText(
                            "User ID and Employee ID must be numbers.");
                }
            }

            else if (E.getSource() == View) {

                Object[] Users = Admin.viewUsers();

                Display.setText("");

                for (int i = 0; i < Users.length; i++) {

                    User U = (User) Users[i];

                    Display.append(
                            "ID: " + U.getUserId()
                            + "\nName: " + U.getFullName()
                            + "\nEmail: " + U.getEmail()
                            + "\nRole: " + U.getRole()
                            + "\n----------------------\n"
                    );
                }
            }

            else if (E.getSource() == Remove) {

                try {

                    int ID = Integer.parseInt(RemoveID.getText());

                    if (ID == Admin.getEmployeeId()) {

                        Message.setText(
                                "You cannot remove your own account.");

                    } else if (Admin.removeEmployee(ID)) {

                        Message.setText("Employee removed successfully.");
                        RemoveID.setText("");

                    } else {

                        Message.setText("Employee not found.");
                    }

                } catch (NumberFormatException Ex) {

                    Message.setText("Enter a valid Employee ID.");
                }
            }

            else if (E.getSource() == Logout) {

                Auth.logout();

                LoginForm Form = new LoginForm(Auth);
                Form.setVisible(true);

                setVisible(false);
            }
        }
    }
}

