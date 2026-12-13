
package ui;

import users.AuthenticationService;
import users.Customer;
import orders.ShoppingCart;
import orders.Order;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerForm extends JFrame {

    private JPanel MyMainPanel;
    private JLabel Message;

    private AuthenticationService Auth;
    private Customer CurrentCustomer;
    private ShoppingCart CurrentCart;
    private Order LastOrder;

    private JLabel Welcome;

    private JButton Browse;
    private JButton Cart;
    private JButton Track;
    private JButton Logout;

    public CustomerForm(AuthenticationService Auth,
            Customer CurrentCustomer,
            ShoppingCart CurrentCart,
            Order LastOrder) {

        this.Auth = Auth;
        this.CurrentCustomer = CurrentCustomer;
        this.CurrentCart = CurrentCart;
        this.LastOrder = LastOrder;

        setTitle("OTLOB - Customer");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        Welcome = new JLabel("Welcome, " + CurrentCustomer.getFullName());
        Welcome.setFont(new Font("Arial", Font.BOLD, 25));
        Welcome.setBounds(180, 100, 450, 50);
        MyMainPanel.add(Welcome);

        Browse = new JButton("Browse Restaurants");
        Browse.setBounds(220, 220, 300, 45);
        MyMainPanel.add(Browse);

        Cart = new JButton("View Shopping Cart");
        Cart.setBounds(220, 300, 300, 45);
        MyMainPanel.add(Cart);

        Track = new JButton("Track Last Order");
        Track.setBounds(220, 380, 300, 45);
        MyMainPanel.add(Track);

        Logout = new JButton("Logout");
        Logout.setBounds(220, 460, 300, 45);
        MyMainPanel.add(Logout);

        Message = new JLabel("");
        Message.setBounds(220, 530, 300, 30);
        MyMainPanel.add(Message);

        add(MyMainPanel);

        Browse.addActionListener(new MyHandler());
        Cart.addActionListener(new MyHandler());
        Track.addActionListener(new MyHandler());
        Logout.addActionListener(new MyHandler());
    }

    public void setLastOrder(Order LastOrder) {

        this.LastOrder = LastOrder;
    }

    private CustomerForm getDashboard() {

        return this;
    }

    private class MyHandler implements ActionListener {

        private CustomerForm CustomerDashboard;

        public MyHandler() {

            CustomerDashboard = getDashboard();
        }

        public void actionPerformed(ActionEvent E) {

            if (E.getSource() == Browse) {

                OtlobGUI Form = new OtlobGUI(
                        CurrentCart, CustomerDashboard);

                Form.setVisible(true);
                setVisible(false);
            }

            else if (E.getSource() == Cart) {

                ShoppingCartForm Form =
                        new ShoppingCartForm(
                                CurrentCart, CustomerDashboard);

                Form.setVisible(true);
                setVisible(false);
            }

            else if (E.getSource() == Track) {

                if (LastOrder == null) {

                    Message.setText("No previous order found.");

                } else {

                    Message.setText(
                        "Order Status: " + LastOrder.getOrderStatus()
                    );
                }
            }

            else if (E.getSource() == Logout) {

                CurrentCustomer.saveCart(CurrentCart);
                Auth.logout();

                LoginForm Form = new LoginForm(Auth);

                Form.setVisible(true);
                setVisible(false);
            }
        }
    }
}
