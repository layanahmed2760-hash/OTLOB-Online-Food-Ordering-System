/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Payments.Voucher;

/**
 *
 * @author judy
 */
public class VoucherForm extends JFrame{
  private JLabel TitleLbl;
    private JLabel CodeLbl;
    private JLabel DiscountLbl;
    private JLabel MessageLbl;

    private JTextField CodeTxt;
    private JTextField DiscountTxt;

    private JButton CreateVoucherBtn;

    public VoucherForm() {

        setTitle("OTLOB - Create Voucher");
        setSize(500, 350);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("Create New Voucher");
        CodeLbl = new JLabel("Voucher Code:");
        DiscountLbl = new JLabel("Discount (EGP):");
        MessageLbl = new JLabel("");

        CodeTxt = new JTextField();
        DiscountTxt = new JTextField();

        CreateVoucherBtn = new JButton("Create Voucher");

        // Position components

        TitleLbl.setBounds(170, 20, 250, 30);

        CodeLbl.setBounds(50, 80, 150, 30);
        CodeTxt.setBounds(200, 80, 200, 30);

        DiscountLbl.setBounds(50, 130, 150, 30);
        DiscountTxt.setBounds(200, 130, 200, 30);

        CreateVoucherBtn.setBounds(150, 190, 200, 40);

        MessageLbl.setBounds(50, 250, 400, 30);

        // Add components

        cp.add(TitleLbl);
        cp.add(CodeLbl);
        cp.add(DiscountLbl);
        cp.add(MessageLbl);
        cp.add(CodeTxt);
        cp.add(DiscountTxt);
        cp.add(CreateVoucherBtn);

        CreateVoucherBtn.addActionListener(new MyHandler());
    }

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(CreateVoucherBtn)) {

                try {

                    String Code = CodeTxt.getText();

                    double Discount =
                            Double.parseDouble(DiscountTxt.getText());

                    if (Code.isEmpty() || Code.contains("~")) {

                        MessageLbl.setText("Invalid voucher code.");
                        return;
                    }

                    if (!(Discount > 0)
                            || Discount == Double.POSITIVE_INFINITY) {

                        MessageLbl.setText("Invalid discount amount.");
                        return;
                    }

                    Voucher MyVoucher = new Voucher(Code, Discount);

                    if (MyVoucher.createVoucher()) {

                        MessageLbl.setText("Voucher created successfully!");

                        CodeTxt.setText("");
                        DiscountTxt.setText("");

                    } else {

                        MessageLbl.setText("Voucher already exists or could not be saved.");
                    }

                } catch (NumberFormatException ex) {

                    MessageLbl.setText("Enter a valid discount amount.");
                }
            }
        }
    }
}
