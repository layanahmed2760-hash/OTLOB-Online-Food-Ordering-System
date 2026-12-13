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
public class Ticket {
    
    private int ticketId;
    private String description;
    private String ticketStatus;

    private TextFileManager MyFileManager =
            new TextFileManager("src/TextFiles/tickets.txt");

    public Ticket() {
    }

    public Ticket(int ticketId, String description, String ticketStatus) {
        this.ticketId = ticketId;
        this.description = description;
        this.ticketStatus = ticketStatus;
    }

    // Getters and Setters

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    // Create Ticket

    public boolean createTicket() {

        String Data = ticketId + "~" + description + "~" + ticketStatus;

       return MyFileManager.Create(Data);
    }

    // Read Tickets

    public Ticket[] ReadTickets() {

        String[] MyLines = (String[]) MyFileManager.Read();
        Ticket[] MyTickets = new Ticket[1000];
        int Count = 0;

        for (int i = 0; i < MyLines.length; i++) {

            if (MyLines[i] != null) {

                String[] Data = TextFileManager.Tokenizer(MyLines[i], '~');

                int TicketID = Integer.parseInt(Data[0]);
                String Description = Data[1];
                String TicketStatus = Data[2];

                MyTickets[Count] = new Ticket(
                        TicketID, Description, TicketStatus
                );

                Count++;
            }
        }

        return MyTickets;
    }

    public boolean closeTicket() {

        ticketStatus = "Closed";

        String Data = ticketId + "~" + description + "~" + ticketStatus;

       return MyFileManager.Update(ticketId, Data);
    }
}
