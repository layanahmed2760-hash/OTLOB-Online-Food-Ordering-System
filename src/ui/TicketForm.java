/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import javax.swing.*;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Payments.Ticket;


/**
 *
 * @author judy
 */
public class TicketForm extends JFrame {
private JLabel TitleLbl;
    private JLabel TicketIDLbl;
    private JLabel MessageLbl;

    private JTextField TicketIDTxt;
    private JTextArea TicketsArea;

    private JButton ViewTicketsBtn;
    private JButton CloseTicketBtn;

    public TicketForm() {

        setTitle("OTLOB - Manage Tickets");
        setSize(650, 500);

        Container cp = getContentPane();
        cp.setLayout(null);

        TitleLbl = new JLabel("Manage Tickets");
        TicketIDLbl = new JLabel("Ticket ID:");
        MessageLbl = new JLabel("");

        TicketIDTxt = new JTextField();
        TicketsArea = new JTextArea();

        ViewTicketsBtn = new JButton("View All Tickets");
        CloseTicketBtn = new JButton("Close Ticket");

        // Position components

        TitleLbl.setBounds(260, 20, 200, 30);

        ViewTicketsBtn.setBounds(220, 65, 200, 35);

        TicketsArea.setBounds(50, 120, 530, 180);

        TicketIDLbl.setBounds(50, 330, 100, 30);
        TicketIDTxt.setBounds(150, 330, 150, 30);
        CloseTicketBtn.setBounds(330, 330, 200, 30);

        MessageLbl.setBounds(50, 390, 530, 30);

        // Add components

        cp.add(TitleLbl);
        cp.add(TicketIDLbl);
        cp.add(MessageLbl);
        cp.add(TicketIDTxt);
        cp.add(TicketsArea);
        cp.add(ViewTicketsBtn);
        cp.add(CloseTicketBtn);

        TicketsArea.setEditable(false);

        ViewTicketsBtn.addActionListener(new MyHandler());
        CloseTicketBtn.addActionListener(new MyHandler());
    }

    // Display all tickets

    public void viewTickets() {

        Ticket MyTicket = new Ticket();

        Ticket[] MyTickets = MyTicket.ReadTickets();

        String Data = "";

        for (int i = 0; i < MyTickets.length; i++) {

            if (MyTickets[i] != null) {

                Data += "Ticket ID: "
                        + MyTickets[i].getTicketId() + "\n";

                Data += "Description: "
                        + MyTickets[i].getDescription() + "\n";

                Data += "Status: "
                        + MyTickets[i].getTicketStatus() + "\n";

                Data += "-----------------------------------\n";
            }
        }

        if (Data.isEmpty()) {

            TicketsArea.setText("No tickets found.");

        } else {

            TicketsArea.setText(Data);
        }
    }

    // Close a selected ticket

    public void closeTicket() {

        try {

            int TicketID =
                    Integer.parseInt(TicketIDTxt.getText());

            Ticket MyTicket = new Ticket();

            Ticket[] MyTickets = MyTicket.ReadTickets();

            for (int i = 0; i < MyTickets.length; i++) {

                if (MyTickets[i] != null) {

                    if (MyTickets[i].getTicketId() == TicketID) {

                        if (MyTickets[i].getTicketStatus()
                                .equals("Closed")) {

                            MessageLbl.setText(
                                    "Ticket is already closed.");

                            return;
                        }

                        if (MyTickets[i].closeTicket()) {

                            MessageLbl.setText(
                                    "Ticket closed successfully!");

                            viewTickets();

                        } else {

                            MessageLbl.setText(
                                    "Could not close ticket.");
                        }

                        return;
                    }
                }
            }

            MessageLbl.setText("Ticket not found.");

        } catch (NumberFormatException ex) {

            MessageLbl.setText("Enter a valid ticket ID.");
        }
    }

    // Handle button clicks

    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource().equals(ViewTicketsBtn)) {

                viewTickets();

            } else if (e.getSource().equals(CloseTicketBtn)) {

                closeTicket();
            }
        }
    }
}