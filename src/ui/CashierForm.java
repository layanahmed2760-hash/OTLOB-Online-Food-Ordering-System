
package ui;

import users.AuthenticationService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CashierForm extends JFrame {

    private AuthenticationService Auth;

    private JButton Orders;
    private JButton Payments;
    private JButton Logout;

    public CashierForm(AuthenticationService Auth) {

        this.Auth = Auth;

        setTitle("OTLOB - Cashier Dashboard");
        setSize(760, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        JLabel Welcome = new JLabel("CASHIER DASHBOARD");
        Welcome.setFont(new Font("Arial", Font.BOLD, 25));
        Welcome.setBounds(220, 100, 350, 50);
        MyMainPanel.add(Welcome);

        Orders = new JButton("View Orders");
        Orders.setBounds(220, 220, 300, 45);
        MyMainPanel.add(Orders);

        Payments = new JButton("Manage Payments");
        Payments.setBounds(220, 290, 300, 45);
        MyMainPanel.add(Payments);

        Logout = new JButton("Logout");
        Logout.setBounds(220, 360, 300, 45);
        MyMainPanel.add(Logout);

        add(MyMainPanel);

        Orders.addActionListener(new MyHandler());
        Payments.addActionListener(new MyHandler());
        Logout.addActionListener(new MyHandler());
    }

    private class MyHandler implements ActionListener {

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Orders) {

                OrderForm Form = new OrderForm(Auth);
                Form.setVisible(true);
                setVisible(false);

            } else if (E.getSource() == Payments) {

                EverythingForm Form = new EverythingForm(Auth);
                Form.setVisible(true);
                setVisible(false);

            } else if (E.getSource() == Logout) {

                Auth.logout();

                LoginForm Form = new LoginForm(Auth);
                Form.setVisible(true);
                setVisible(false);
            }
        }
    }
}
