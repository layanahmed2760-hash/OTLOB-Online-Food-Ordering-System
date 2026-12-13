/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;
import java.io.Serializable;
import java.util.ArrayList;
import storage.BinaryFileManager;
/**
 *
 * @author judy
 */
public class Invoice implements Serializable {

    private int invoiceId;
    private double finalAmount;
    private String paymentType;
    private String paymentStatus;

    public Invoice() {
    }

    public Invoice(int invoiceId, double finalAmount,
                   String paymentType, String paymentStatus) {

        this.invoiceId = invoiceId;
        this.finalAmount = finalAmount;
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public boolean generateInvoice() {

        BinaryFileManager MyFileManager = new BinaryFileManager();

        ArrayList<Invoice> MyInvoices = ReadInvoices();

        MyInvoices.add(this);

        return MyFileManager.saveListToBinaryFile(
            "src/TextFiles/invoices.dat",
            MyInvoices
        );
    }

    public ArrayList<Invoice> ReadInvoices() {

        BinaryFileManager MyFileManager = new BinaryFileManager();

        ArrayList<Invoice> MyInvoices =
            (ArrayList<Invoice>) MyFileManager.readListFromBinaryFile(
                "src/TextFiles/invoices.dat"
            );

        return MyInvoices;
    }
}

