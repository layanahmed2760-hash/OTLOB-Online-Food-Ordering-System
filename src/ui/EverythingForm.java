
package ui;

import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import Payments.*;
import users.AuthenticationService;

public class EverythingForm extends JFrame {

    private AuthenticationService Auth;

    private JLabel TitleLbl;
    private JLabel EmployeeLbl;

    private JButton VoucherBtn;
    private JButton TicketsBtn;
    private JButton RecordsBtn;
    private JButton BackBtn;

    public EverythingForm() {

        setTitle("OTLOB - Everything Form");
        setSize(600, 550);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("OTLOB - Payments and Order Management");

        EmployeeLbl = new JLabel("Payment related operations ");

        VoucherBtn = new JButton("Create Voucher");
        TicketsBtn = new JButton("Manage Tickets");
        RecordsBtn = new JButton("View Payments and Invoices");
        BackBtn = new JButton("Back to Dashboard");

        // Position components

        TitleLbl.setBounds(170, 20, 400, 30);

        EmployeeLbl.setBounds(100, 200, 200, 30);

        VoucherBtn.setBounds(50, 240, 480, 40);
        TicketsBtn.setBounds(50, 300, 480, 40);
        RecordsBtn.setBounds(50, 360, 480, 40);
        BackBtn.setBounds(50, 420, 480, 40);

        // Add components

        cp.add(TitleLbl);
        cp.add(EmployeeLbl);
        cp.add(VoucherBtn);
        cp.add(TicketsBtn);
        cp.add(RecordsBtn);
        cp.add(BackBtn);

        BackBtn.setVisible(false);

        // ActionListeners

        VoucherBtn.addActionListener(new MyHandler());
        TicketsBtn.addActionListener(new MyHandler());
        RecordsBtn.addActionListener(new MyHandler());
        BackBtn.addActionListener(new MyHandler());
    }

    public EverythingForm(AuthenticationService Auth) {

        this();
        this.Auth = Auth;

        BackBtn.setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Generate next test order ID

    public int getNextOrderID() {

        Payment MyPayment = new Payment();

        ArrayList<Payment> MyPayments =
                MyPayment.ReadPayments();

        int MaxID = 0;

        for (int i = 0; i < MyPayments.size(); i++) {

            if (MyPayments.get(i).getOrderId() > MaxID) {

                MaxID = MyPayments.get(i).getOrderId();
            }
        }

        return MaxID + 1;
    }

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(VoucherBtn)) {

                VoucherForm MyForm = new VoucherForm();

                MyForm.setDefaultCloseOperation(
                        JFrame.DISPOSE_ON_CLOSE);

                MyForm.setVisible(true);

            } else if (e.getSource().equals(TicketsBtn)) {

                TicketForm MyForm = new TicketForm();

                MyForm.setDefaultCloseOperation(
                        JFrame.DISPOSE_ON_CLOSE);

                MyForm.setVisible(true);

            } else if (e.getSource().equals(RecordsBtn)) {

                PaymentRecordsForm MyForm =
                        new PaymentRecordsForm();

                MyForm.setDefaultCloseOperation(
                        JFrame.DISPOSE_ON_CLOSE);

                MyForm.setVisible(true);

            } else if (e.getSource().equals(BackBtn)) {

                CashierForm Form = new CashierForm(Auth);
                Form.setVisible(true);
                setVisible(false);
            }
        }
    }
}
