/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Payments;
import storage.TextFileManager;
/**
 *
 * @author judy
 */
public class Voucher implements Discountable {
    private String voucherCode;
    private double discountValue;
    private TextFileManager MyFileManager = new TextFileManager("src/TextFiles/vouchers.txt");
        public Voucher() {
    }

    public Voucher(String voucherCode, double discountValue) {
        this.voucherCode = voucherCode;
        this.discountValue = discountValue;
    }
     public boolean validateVoucher() {

        String[] MyLines = (String[]) MyFileManager.Read();

        for (int i = 0; i < MyLines.length; i++) {

            if (MyLines[i] != null) {

                String[] Data = TextFileManager.Tokenizer(MyLines[i], '~');

                if (Data[0].equals(voucherCode)) {
                    discountValue = Double.parseDouble(Data[1]);
                    return true;
                }
            }
        }

        return false;
    }
     public boolean createVoucher() {

    if (voucherCode == null || voucherCode.isEmpty()
            || voucherCode.contains("~")
            || discountValue <= 0) {
        return false;
    }

    Voucher ExistingVoucher = new Voucher(voucherCode, 0);

    if (ExistingVoucher.validateVoucher()) {
        return false;
    }

    String Data = voucherCode + "~" + discountValue;

    return MyFileManager.Create(Data);
}

    @Override
    public double calculateDiscount() {
        return discountValue;
    }

    
}
