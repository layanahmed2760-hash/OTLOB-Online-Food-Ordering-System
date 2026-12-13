/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Payments.*;

/**
 *
 * @author judy
 */
public class PaymentForm extends JFrame {
    private int OrderID;
    private double Total;
    private double FinalAmount;

    private JLabel TitleLbl;
    private JLabel OrderIDLbl;
    private JLabel TotalLbl;
    private JLabel VoucherLbl;
    private JLabel FinalAmountLbl;
    private JLabel MessageLbl;

    private JTextField VoucherTxt;

    private JButton ApplyVoucherBtn;
    private JButton CashBtn;
    private JButton VisaBtn;

    // w da cash
    private JLabel CashReceivedLbl;
    private JTextField CashReceivedTxt;
    private JButton ConfirmCashBtn;
    private JLabel ChangeLbl;

    //  akher haga visa
    private JLabel CardNumberLbl;
    private JTextField CardNumberTxt;
    private JButton ConfirmVisaBtn;
private OrderTracker MyTracker;
    private boolean PaymentSaved = false;
    private OrderForm MyOrderForm;
    private JButton BackBtn;

    public PaymentForm(int OrderID, double Total) {

        this.OrderID = OrderID;
        this.Total = Total;
        this.FinalAmount = Total;

        setTitle("OTLOB - Payment");
        setSize(600, 550);

        Container cp = getContentPane();
        cp.setLayout(null);

        // el outputs 

        TitleLbl = new JLabel("Checkout and Payment");
        OrderIDLbl = new JLabel("Order ID: " + OrderID);
        TotalLbl = new JLabel("Total: " + Total + " EGP");
        VoucherLbl = new JLabel("Voucher Code:");
        FinalAmountLbl = new JLabel("Final Amount: "
                + FinalAmount + " EGP");

        MessageLbl = new JLabel("");

        VoucherTxt = new JTextField();

        ApplyVoucherBtn = new JButton("Apply Voucher");
        CashBtn = new JButton("Cash Payment");
        VisaBtn = new JButton("Visa Payment");

        // outputs cahs

        CashReceivedLbl = new JLabel("Cash Received:");
        CashReceivedTxt = new JTextField();
        ConfirmCashBtn = new JButton("Confirm Cash");
        ChangeLbl = new JLabel("");

        // outputs ll visa

        CardNumberLbl = new JLabel("Demo Card Number:");
        CardNumberTxt = new JTextField();
        ConfirmVisaBtn = new JButton("Confirm Visa");

        // mesaurments 

        TitleLbl.setBounds(220, 20, 250, 30);
        OrderIDLbl.setBounds(50, 70, 300, 30);
        TotalLbl.setBounds(50, 110, 300, 30);

        VoucherLbl.setBounds(50, 160, 120, 30);
        VoucherTxt.setBounds(180, 160, 180, 30);
        ApplyVoucherBtn.setBounds(380, 160, 150, 30);

        FinalAmountLbl.setBounds(50, 220, 350, 30);

        CashBtn.setBounds(50, 290, 220, 45);
        VisaBtn.setBounds(300, 290, 220, 45);

        MessageLbl.setBounds(50, 440, 480, 30);

        // cash m

        CashReceivedLbl.setBounds(50, 350, 130, 30);
        CashReceivedTxt.setBounds(180, 350, 150, 30);
        ConfirmCashBtn.setBounds(350, 350, 170, 30);

        ChangeLbl.setBounds(50, 400, 400, 30);

        // visa m 

        CardNumberLbl.setBounds(50, 350, 130, 30);
        CardNumberTxt.setBounds(180, 350, 150, 30);
        ConfirmVisaBtn.setBounds(350, 350, 170, 30);

   

        cp.add(TitleLbl);
        cp.add(OrderIDLbl);
        cp.add(TotalLbl);
        cp.add(VoucherLbl);
        cp.add(VoucherTxt);
        cp.add(ApplyVoucherBtn);
        cp.add(FinalAmountLbl);
        cp.add(CashBtn);
        cp.add(VisaBtn);
        cp.add(MessageLbl);



        cp.add(CashReceivedLbl);
        cp.add(CashReceivedTxt);
        cp.add(ConfirmCashBtn);
        cp.add(ChangeLbl);

    

        cp.add(CardNumberLbl);
        cp.add(CardNumberTxt);
        cp.add(ConfirmVisaBtn);



        CashReceivedLbl.setVisible(false);
        CashReceivedTxt.setVisible(false);
        ConfirmCashBtn.setVisible(false);
        ChangeLbl.setVisible(false);

        CardNumberLbl.setVisible(false);
        CardNumberTxt.setVisible(false);
        ConfirmVisaBtn.setVisible(false);


        ApplyVoucherBtn.addActionListener(new MyHandler());
        CashBtn.addActionListener(new MyHandler());
        VisaBtn.addActionListener(new MyHandler());
        ConfirmCashBtn.addActionListener(new MyHandler());
        ConfirmVisaBtn.addActionListener(new MyHandler());
    }


    public PaymentForm(int OrderID, double Total, OrderForm MyOrderForm) {
        this(OrderID, Total);
        this.MyOrderForm = MyOrderForm;
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        BackBtn = new JButton("Back to Order");
        BackBtn.setBounds(50, 475, 220, 30);
        getContentPane().add(BackBtn);
        BackBtn.addActionListener(new MyHandler());
    }

    public void applyVoucher() {

        String Code = VoucherTxt.getText();

        Voucher MyVoucher = new Voucher(Code, 0);

        if (MyVoucher.validateVoucher()) {

            FinalAmount = Total - MyVoucher.calculateDiscount();

            if (FinalAmount < 0) {
                FinalAmount = 0;
            }

            FinalAmountLbl.setText("Final Amount: "
                    + FinalAmount + " EGP");

            MessageLbl.setText("Voucher applied successfully!");

        } else {

            FinalAmount = Total;

            FinalAmountLbl.setText("Final Amount: "
                    + FinalAmount + " EGP");

            MessageLbl.setText("Invalid voucher code.");
        }
    }

    // Display cash components

    public void showCashPayment() {

        CashReceivedLbl.setVisible(true);
        CashReceivedTxt.setVisible(true);
        ConfirmCashBtn.setVisible(true);
        ChangeLbl.setVisible(true);

        CardNumberLbl.setVisible(false);
        CardNumberTxt.setVisible(false);
        ConfirmVisaBtn.setVisible(false);

        MessageLbl.setText("");
        ChangeLbl.setText("");
    }

    // Display Visa components

    public void showVisaPayment() {

        CashReceivedLbl.setVisible(false);
        CashReceivedTxt.setVisible(false);
        ConfirmCashBtn.setVisible(false);
        ChangeLbl.setVisible(false);

        CardNumberLbl.setVisible(true);
        CardNumberTxt.setVisible(true);
        ConfirmVisaBtn.setVisible(true);

        MessageLbl.setText("");
    }

    // Process cash payment

    public void processCashPayment() {

        if (PaymentSaved) {
            return;
        }

        try {

            double CashReceived =
                    Double.parseDouble(CashReceivedTxt.getText());

            if (!(CashReceived >= FinalAmount)
                    || CashReceived == Double.POSITIVE_INFINITY) {

                MessageLbl.setText("Invalid or insufficient cash.");
                return;
            }

            CashPayment Cash =
                    new CashPayment(CashReceived, FinalAmount);

            PaymentService Service =
                    new PaymentService(Cash, null);

            if (Service.processCash(FinalAmount)) {

                savePayment(Cash, "Cash");

                if (PaymentSaved) {
                    ChangeLbl.setText("Change: "
                            + Cash.calculateChange() + " EGP");
                }

            } else {

                MessageLbl.setText("Insufficient cash.");
            }

        } catch (NumberFormatException ex) {

            MessageLbl.setText("Enter a valid cash amount.");
        }
    }

    // Process simulated Visa payment

    public void processVisaPayment() {

        if (PaymentSaved) {
            return;
        }

        String CardNumber = CardNumberTxt.getText();

        if (CardNumber.length() != 16) {

            MessageLbl.setText("Enter a 16-digit demo card number.");
            return;
        }

        for (int i = 0; i < CardNumber.length(); i++) {

            if (CardNumber.charAt(i) < '0'
                    || CardNumber.charAt(i) > '9') {

                MessageLbl.setText("Invalid card number.");
                return;
            }
        }

        String MaskedNumber = "****"
                + CardNumber.substring(CardNumber.length() - 4);

        VisaPayment Visa = new VisaPayment(MaskedNumber);

        PaymentService Service =
                new PaymentService(null, Visa);

        if (Service.processVisa(FinalAmount)) {

            savePayment(Visa, "Visa");

        } else {

            MessageLbl.setText("Visa payment failed.");
        }
    }

    // Save payment and generate invoice

    public void savePayment(Payment MyPayment, String PaymentType) {

        if (PaymentSaved) {
            return;
        }

        PaymentSaved = MyPayment.CreatePayment(
                OrderID,
                OrderID,
                MyPayment.getPaymentStatus(),
                FinalAmount
        );

        if (!PaymentSaved) {

            MessageLbl.setText("Could not save payment.");
            return;
        }

        // Prevent repeated payment

        CashBtn.setEnabled(false);
        VisaBtn.setEnabled(false);
        ConfirmCashBtn.setEnabled(false);
        ConfirmVisaBtn.setEnabled(false);
        ApplyVoucherBtn.setEnabled(false);
        VoucherTxt.setEnabled(false);
        CashReceivedTxt.setEnabled(false);
        CardNumberTxt.setEnabled(false);

        CardNumberTxt.setText("");

        if (MyOrderForm != null) {
            if (!MyOrderForm.completePaidOrder()) {
                MessageLbl.setText("Payment saved, but order could not be saved.");
                BackBtn.setEnabled(false);
                return;
            }
        }

        // Generate invoice

        Invoice MyInvoice = new Invoice(
                OrderID,
                FinalAmount,
                PaymentType,
                MyPayment.getPaymentStatus()
        );

        boolean InvoiceSaved = MyInvoice.generateInvoice();
        Ticket MyTicket = new Ticket(
        OrderID,
        "Order " + OrderID + " placed successfully",
        "Open"
);

boolean TicketSaved = MyTicket.createTicket();

if (!TicketSaved) {
    JOptionPane.showMessageDialog(this,
            "Could not create ticket.");
}
PaymentService Service = new PaymentService(null, null);

MyTracker = Service.startOrderTracking(OrderID);
OrderTrackingForm TrackingForm =
        new OrderTrackingForm(MyTracker);

TrackingForm.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

TrackingForm.setVisible(true);

        if (InvoiceSaved) {

               MessageLbl.setText("Payment successful! Invoice generated.");

    InvoiceForm MyForm = new InvoiceForm(MyInvoice);

    MyForm.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    MyForm.setVisible(true);

        } else {

            MessageLbl.setText("Payment saved, but invoice could not be saved.");
        }
    }

    // Handle button clicks

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(BackBtn)) {
                if (PaymentSaved) {
                    MyOrderForm.setVisible(true);
                } else {
                    MyOrderForm.returnFromPayment();
                }
                setVisible(false);
            } else if (e.getSource().equals(ApplyVoucherBtn)) {

                applyVoucher();

            } else if (e.getSource().equals(CashBtn)) {

                showCashPayment();

            } else if (e.getSource().equals(VisaBtn)) {

                showVisaPayment();

            } else if (e.getSource().equals(ConfirmCashBtn)) {

                processCashPayment();

            } else if (e.getSource().equals(ConfirmVisaBtn)) {

                processVisaPayment();
            }
        }
    }
}

