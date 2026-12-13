/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
/**
 *
 * @author judy
 */
import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Payments.OrderTracker;

public class OrderTrackingForm extends JFrame {

    private OrderTracker MyTracker;

    private JLabel TitleLbl;
    private JLabel OrderIDLbl;
    private JLabel StatusLbl;

    private JButton RefreshBtn;

    public OrderTrackingForm(OrderTracker MyTracker) {

        this.MyTracker = MyTracker;

        setTitle("OTLOB - Order Tracking");
        setSize(500, 350);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("Track Your Order");

        OrderIDLbl = new JLabel("Order ID: "
                + MyTracker.getOrderId());

        StatusLbl = new JLabel("Order Status: "
                + MyTracker.getOrderStatus());

        RefreshBtn = new JButton("Refresh Status");

        // Position components

        TitleLbl.setBounds(180, 20, 250, 30);
        OrderIDLbl.setBounds(50, 80, 350, 30);
        StatusLbl.setBounds(50, 130, 400, 30);
        RefreshBtn.setBounds(150, 200, 200, 40);

        // Add components

        cp.add(TitleLbl);
        cp.add(OrderIDLbl);
        cp.add(StatusLbl);
        cp.add(RefreshBtn);

        RefreshBtn.addActionListener(new MyHandler());
    }

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(RefreshBtn)) {

                StatusLbl.setText("Order Status: "
                        + MyTracker.getOrderStatus());
            }
        }
    }
}
