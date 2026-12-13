/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import javax.swing.*;
import java.awt.Container;
import Payments.Invoice;
/**
 *
 * @author judy
 */
public class InvoiceForm extends JFrame{
      private JLabel TitleLbl;
    private JLabel InvoiceIDLbl;
    private JLabel AmountLbl;
    private JLabel PaymentTypeLbl;
    private JLabel PaymentStatusLbl;
    private JLabel ThankYouLbl;

    public InvoiceForm(Invoice MyInvoice) {

        setTitle("OTLOB - Invoice");
        setSize(450, 350);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("OTLOB - Payment Invoice");

        InvoiceIDLbl = new JLabel("Invoice ID: "
                + MyInvoice.getInvoiceId());

        AmountLbl = new JLabel("Final Amount: "
                + MyInvoice.getFinalAmount() + " EGP");

        PaymentTypeLbl = new JLabel("Payment Type: "
                + MyInvoice.getPaymentType());

        PaymentStatusLbl = new JLabel("Payment Status: "
                + MyInvoice.getPaymentStatus());

        ThankYouLbl = new JLabel("Thank you for ordering from OTLOB!");

        TitleLbl.setBounds(130, 20, 300, 30);
        InvoiceIDLbl.setBounds(50, 70, 300, 30);
        AmountLbl.setBounds(50, 110, 300, 30);
        PaymentTypeLbl.setBounds(50, 150, 300, 30);
        PaymentStatusLbl.setBounds(50, 190, 300, 30);
        ThankYouLbl.setBounds(50, 250, 350, 30);

        cp.add(TitleLbl);
        cp.add(InvoiceIDLbl);
        cp.add(AmountLbl);
        cp.add(PaymentTypeLbl);
        cp.add(PaymentStatusLbl);
        cp.add(ThankYouLbl);
    }
    
}
