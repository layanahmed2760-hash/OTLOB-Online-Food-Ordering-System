package otlob;
import ui.LoginForm;
import javax.swing.JFrame;
public class Main {
    public static void main(String[] args) {
        LoginForm MyForm=new LoginForm();
        MyForm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyForm.setVisible(true);
    }
}
