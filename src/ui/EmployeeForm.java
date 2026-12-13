
package ui;

import users.AuthenticationService;
import users.RestaurantManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeForm extends JFrame {

    private JPanel MyMainPanel;
    private JLabel Message;

    private AuthenticationService Auth;

    private JLabel Welcome;

    private JButton Browse;
    private JButton Manage;
    private JButton Orders;
    private JButton Logout;

    public EmployeeForm(AuthenticationService Auth) {

        this.Auth = Auth;

        setTitle("OTLOB - Employee");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        Welcome = new JLabel("Welcome to the Employee Menu");
        Welcome.setFont(new Font("Arial", Font.BOLD, 25));
        Welcome.setBounds(170, 100, 450, 50);
        MyMainPanel.add(Welcome);

        Browse = new JButton("View Restaurants");
        Browse.setBounds(220, 210, 300, 45);
        MyMainPanel.add(Browse);

        Manage = new JButton("Manage Food Items");
        Manage.setBounds(220, 290, 300, 45);
        MyMainPanel.add(Manage);

        Orders = new JButton("View Orders");
        Orders.setBounds(220, 370, 300, 45);
        MyMainPanel.add(Orders);

        Logout = new JButton("Logout");
        Logout.setBounds(220, 450, 300, 45);
        MyMainPanel.add(Logout);

        Message = new JLabel("");
        Message.setBounds(220, 520, 300, 30);
        MyMainPanel.add(Message);

        add(MyMainPanel);

        Browse.addActionListener(new MyHandler());
        Manage.addActionListener(new MyHandler());
        Orders.addActionListener(new MyHandler());
        Logout.addActionListener(new MyHandler());
    }

    private JFrame getDashboard() {

        return this;
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Browse) {

                OtlobGUI Form = new OtlobGUI(getDashboard());

                Form.setVisible(true);
                setVisible(false);
            }

            else if (E.getSource() == Manage) {

                if (Auth.getCurrentUser() instanceof RestaurantManager) {

                    ManageFoodForm Form = new ManageFoodForm(Auth);

                    Form.setVisible(true);
                    setVisible(false);

                } else {

                    Message.setText("Manager access required.");
                }
            }

            else if (E.getSource() == Orders) {

                OrderForm Form = new OrderForm(Auth);

                Form.setVisible(true);
                setVisible(false);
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
