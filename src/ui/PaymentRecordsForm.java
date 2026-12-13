/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import Payments.*;
/**
 *
 * @author judy
 */
public class PaymentRecordsForm extends JFrame {
 
    private JLabel TitleLbl;
    private JButton ViewPaymentsBtn;
    private JButton ViewInvoicesBtn;
    private JTextArea RecordsArea;
    private JScrollPane RecordsScroll;

    public PaymentRecordsForm() {

        setTitle("OTLOB - Payment Records");
        setSize(850, 700);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("Payment and Invoice Records");

        ViewPaymentsBtn = new JButton("View Payments");
        ViewInvoicesBtn = new JButton("View Invoices");

        RecordsArea = new JTextArea();
        RecordsArea.setEditable(false);

        RecordsScroll = new JScrollPane(RecordsArea);

        // Position components

        TitleLbl.setBounds(300, 20, 300, 30);

        ViewPaymentsBtn.setBounds(50, 70, 350, 40);
        ViewInvoicesBtn.setBounds(430, 70, 350, 40);

        RecordsScroll.setBounds(50, 140, 730, 480);

        // Add components

        cp.add(TitleLbl);
        cp.add(ViewPaymentsBtn);
        cp.add(ViewInvoicesBtn);
        cp.add(RecordsScroll);

        ViewPaymentsBtn.addActionListener(new MyHandler());
        ViewInvoicesBtn.addActionListener(new MyHandler());
    }

    // Display saved payments

    public void viewPayments() {

        Payment MyPayment = new Payment();

        ArrayList<Payment> MyPayments =
                MyPayment.ReadPayments();

        String Data = "";

        for (int i = 0; i < MyPayments.size(); i++) {

            Payment P = MyPayments.get(i);

            Data += "Payment ID: "
                    + P.getPaymentId() + "\n";

            Data += "Order ID: "
                    + P.getOrderId() + "\n";

            Data += "Amount: "
                    + P.getAmount() + " EGP\n";

            Data += "Status: "
                    + P.getPaymentStatus() + "\n";

            Data += "--------------------------------\n";
        }

        if (Data.isEmpty()) {

            RecordsArea.setText("No payments found.");

        } else {

            RecordsArea.setText(Data);
        }
    }

    // Display saved invoices

    public void viewInvoices() {

        Invoice MyInvoice = new Invoice();

        ArrayList<Invoice> MyInvoices =
                MyInvoice.ReadInvoices();

        String Data = "";

        for (int i = 0; i < MyInvoices.size(); i++) {

            Invoice Inv = MyInvoices.get(i);

            Data += "Invoice ID: "
                    + Inv.getInvoiceId() + "\n";

            Data += "Final Amount: "
                    + Inv.getFinalAmount() + " EGP\n";

            Data += "Payment Type: "
                    + Inv.getPaymentType() + "\n";

            Data += "Payment Status: "
                    + Inv.getPaymentStatus() + "\n";

            Data += "--------------------------------\n";
        }

        if (Data.isEmpty()) {

            RecordsArea.setText("No invoices found.");

        } else {

            RecordsArea.setText(Data);
        }
    }

    // Handle button clicks

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(ViewPaymentsBtn)) {

                viewPayments();

            } else if (e.getSource().equals(ViewInvoicesBtn)) {

                viewInvoices();
            }
        }
    }
}
