
package ui;

import users.AuthenticationService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RestaurantManagerForm extends JFrame {

    private AuthenticationService Auth;

    private JButton Manage;
    private JButton Restaurants;
    private JButton Orders;
    private JButton Logout;

    public RestaurantManagerForm(AuthenticationService Auth) {

        this.Auth = Auth;

        setTitle("OTLOB - Restaurant Manager Dashboard");
        setSize(760, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        JLabel Welcome = new JLabel("RESTAURANT MANAGER DASHBOARD");
        Welcome.setFont(new Font("Arial", Font.BOLD, 22));
        Welcome.setBounds(140, 90, 500, 50);
        MyMainPanel.add(Welcome);

        Manage = new JButton("Manage Food Items");
        Manage.setBounds(220, 190, 300, 45);
        MyMainPanel.add(Manage);

        Restaurants = new JButton("View Restaurants");
        Restaurants.setBounds(220, 270, 300, 45);
        MyMainPanel.add(Restaurants);

        Orders = new JButton("View Orders");
        Orders.setBounds(220, 350, 300, 45);
        MyMainPanel.add(Orders);

        Logout = new JButton("Logout");
        Logout.setBounds(220, 430, 300, 45);
        MyMainPanel.add(Logout);

        add(MyMainPanel);

        Manage.addActionListener(new MyHandler());
        Restaurants.addActionListener(new MyHandler());
        Orders.addActionListener(new MyHandler());
        Logout.addActionListener(new MyHandler());
    }

    private JFrame getDashboard() {

        return this;
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Manage) {

                ManageFoodForm Form = new ManageFoodForm(Auth);

                Form.setVisible(true);
                setVisible(false);
            }

            else if (E.getSource() == Restaurants) {

                OtlobGUI Form = new OtlobGUI(getDashboard());

                Form.setVisible(true);
                setVisible(false);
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
