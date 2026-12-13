package ui;

import users.*;
import orders.*;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;
import javax.swing.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import network.OrderServer;
import network.OrderClient;

public class OrderForm extends JFrame {

    public JPanel MyMainPanel;
    public JLabel Title, Total, Status, Message;
    public JTextField OrderID, OrderDate;
    public JButton PlaceOrder, TrackOrder, Back;

    private JTextField Street, City, Building;
    private JLabel AddressInfo;
    private JComboBox<String> NewStatus;
    private JButton UpdateStatus;

    private ShoppingCart CurrentCart;
    private OrderService MyOrderService;
    private Order CurrentOrder;
    private AuthenticationService Auth;
    private ShoppingCartForm CartForm;

    public OrderForm(ShoppingCart CurrentCart) {

        this.CurrentCart = CurrentCart;
        MyOrderService = new OrderService();

        setTitle("OTLOB - Order Management");
        setSize(760, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MyMainPanel = new JPanel();
        MyMainPanel.setLayout(null);
        MyMainPanel.setBackground(Color.WHITE);

        Title = new JLabel("ORDER MANAGEMENT");
        Title.setBounds(20, 15, 700, 30);
        MyMainPanel.add(Title);

        OrderID = new JTextField();
        OrderDate = new JTextField();
        OrderDate.setEditable(false);

        AddField("Order ID:", OrderID, 65);
        AddField("Order Date:", OrderDate, 110);

        Total = new JLabel("Order Total: ");
        Total.setBounds(20, 160, 700, 30);
        MyMainPanel.add(Total);

        Status = new JLabel("Order Status: ");
        Status.setBounds(20, 200, 700, 30);
        MyMainPanel.add(Status);

        PlaceOrder = new JButton("Place Order");
        TrackOrder = new JButton("Track Order");
        Back = new JButton("Back to Shopping Cart");

        PlaceOrder.setBounds(20, 370, 700, 30);
        TrackOrder.setBounds(20, 410, 700, 30);
        Back.setBounds(20, 450, 700, 30);

        MyMainPanel.add(PlaceOrder);
        MyMainPanel.add(TrackOrder);
        MyMainPanel.add(Back);

        PlaceOrder.addActionListener(new MyHandler());
        TrackOrder.addActionListener(new MyHandler());
        Back.addActionListener(new MyHandler());

        Message = new JLabel("");
        Message.setBounds(20, 500, 700, 40);
        MyMainPanel.add(Message);

        // Customer interface
        if (CurrentCart != null) {

            Title.setText("CUSTOMER CHECKOUT");

            // Automatically generate Order ID
            int NextID = 1;
            ArrayList<Order> Orders = Order.readAllOrders();

            for (int i = 0; i < Orders.size(); i++) {
                if (Orders.get(i).getOrderId() >= NextID) {
                    NextID = Orders.get(i).getOrderId() + 1;
                }
            }

            OrderID.setText("" + NextID);
            OrderID.setEditable(false);

            // Automatically generate order date
            Date Today = new Date();
            SimpleDateFormat Format = new SimpleDateFormat("dd-MM-yyyy");
            OrderDate.setText(Format.format(Today));

            // Delivery address
            Street = new JTextField();
            City = new JTextField();
            Building = new JTextField();

            AddField("Street:", Street, 240);
            AddField("City:", City, 280);
            AddField("Building Number:", Building, 320);

            Total.setText("Order Total: "
                    + CurrentCart.calculateSubtotal());

            TrackOrder.setEnabled(false);

        } else {

            // Employee interface
            PlaceOrder.setVisible(false);

            TrackOrder.setText("Search Order");
            TrackOrder.setBounds(20, 290, 700, 30);

            Back.setText("Back to Dashboard");

            AddressInfo = new JLabel("Delivery Address: ");
            AddressInfo.setBounds(20, 240, 700, 30);
            MyMainPanel.add(AddressInfo);
        }

        add(MyMainPanel);
    }

    private void AddField(String Name, JTextField Field, int Y) {

        JLabel Label = new JLabel(Name);
        Label.setBounds(20, Y, 150, 30);
        Field.setBounds(180, Y, 300, 30);

        MyMainPanel.add(Label);
        MyMainPanel.add(Field);
    }

    public OrderForm(ShoppingCart CurrentCart,
                     ShoppingCartForm CartForm) {

        this(CurrentCart);
        this.CartForm = CartForm;
    }

    public OrderForm(AuthenticationService Auth) {

        this((ShoppingCart) null);
        this.Auth = Auth;

        // Restaurant Manager interface
        if (Auth.getCurrentUser() instanceof RestaurantManager) {

            Title.setText("MANAGER - ORDER MANAGEMENT");

            String[] Options = {
                "Confirmed",
                "Preparing",
                "Out for delivery",
                "Delivered"
            };

            NewStatus = new JComboBox<String>(Options);
            NewStatus.setBounds(20, 340, 330, 30);
            MyMainPanel.add(NewStatus);

            UpdateStatus = new JButton("Update Order Status");
            UpdateStatus.setBounds(370, 340, 350, 30);
            UpdateStatus.setEnabled(false);
            UpdateStatus.addActionListener(new MyHandler());

            MyMainPanel.add(UpdateStatus);

        } else {
            Title.setText("EMPLOYEE - ORDER MANAGEMENT");
        }
    }

    private boolean CreateOrder() {

        try {

            int ID = Integer.parseInt(OrderID.getText());
            int BuildingNumber = Integer.parseInt(Building.getText());

            if (CurrentCart.getItemCount() == 0) {
                Message.setText("Shopping cart is empty.");
                return false;
            }

            MyOrderService = new OrderService();

            if (MyOrderService.findOrder(ID) != null) {
                Message.setText("Order ID already exists.");
                return false;
            }

            Address Delivery = new Address(
                    ID,
                    Street.getText().trim(),
                    City.getText().trim(),
                    BuildingNumber);

            if (!Delivery.validateAddress()) {
                Message.setText("Enter a valid delivery address.");
                return false;
            }

            CurrentOrder = new Order(
                    ID, OrderDate.getText(), "Pending");

            CurrentOrder.setDeliveryAddress(Delivery);

            for (int i = 0; i < CurrentCart.getItemCount(); i++) {

                OrderItem Item = new OrderItem(
                        CurrentCart.getQuantity(i),
                        CurrentCart.getItem(i).getPrice());

                if (!CurrentOrder.addOrderItem(Item,
                        CurrentCart.getItem(i).getItemId())) {

                    CurrentOrder = null;
                    return false;
                }
            }

            MyOrderService.setOrder(CurrentOrder);
            return true;

        } catch (NumberFormatException E) {

            Message.setText("Enter a valid building number.");
            return false;
        }
    }

    private OrderForm getOrderForm() {
        return this;
    }

    public void returnFromPayment() {

        CurrentOrder = null;
        MyOrderService = new OrderService();
        setVisible(true);
    }

    public boolean completePaidOrder() {

    if (MyOrderService.placeOrder()) {

        Status.setText("Order Status: Confirmed");

        if (CartForm != null) {
            CartForm.setLastOrder(CurrentOrder);
        }

        CurrentCart.clearCart();

        if (CurrentCart.saveCart()) {
            Message.setText("Order placed successfully.");
        } else {
            Message.setText("Order saved, but cart was not saved.");
        }

        // Networking
        OrderServer Server = new OrderServer();

        if (Server.startServerInBackground(
                "Order " + CurrentOrder.getOrderId()
                + " confirmed successfully.")) {

            OrderClient Client = new OrderClient();

            String Reply = Client.receiveMessage();

            Message.setText(Reply);

        } else {

            Message.setText(
                    "Order saved, but server connection failed.");
        }

        PlaceOrder.setEnabled(false);
        TrackOrder.setEnabled(true);

        Street.setEditable(false);
        City.setEditable(false);
        Building.setEditable(false);

        return true;
    }

    Message.setText("Order could not be saved.");
    return false;
}
    private class MyHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent E) {

            // Customer places an order
            if (E.getSource() == PlaceOrder) {

                if (CreateOrder()) {

                    PaymentForm Form = new PaymentForm(
                            CurrentOrder.getOrderId(),
                            CurrentOrder.getTotalAmount(),
                            getOrderForm());

                    Form.setVisible(true);
                    setVisible(false);
                }
            }

            // Track or search for an order
            else if (E.getSource() == TrackOrder) {

                MyOrderService = new OrderService();

                if (CurrentCart != null) {

                    Status.setText("Order Status: "
                            + MyOrderService.trackOrder(
                                    CurrentOrder.getOrderId()));

                } else {

                    CurrentOrder = null;

                    if (UpdateStatus != null) {
                        UpdateStatus.setEnabled(false);
                    }

                    OrderDate.setText("");
                    Total.setText("Order Total: ");
                    Status.setText("Order Status: ");
                    AddressInfo.setText("Delivery Address: ");

                    try {

                        int ID = Integer.parseInt(OrderID.getText());
                        CurrentOrder = MyOrderService.findOrder(ID);

                        if (CurrentOrder == null) {
                            Message.setText("Order not found.");
                            return;
                        }

                        OrderDate.setText(CurrentOrder.getOrderDate());

                        Total.setText("Order Total: "
                                + CurrentOrder.getTotalAmount());

                        Status.setText("Order Status: "
                                + CurrentOrder.getOrderStatus());

                        Address Delivery =
                                CurrentOrder.getDeliveryAddress();

                        if (Delivery != null) {

                            AddressInfo.setText("Delivery Address: "
                                    + Delivery.getBuildingNumber() + " "
                                    + Delivery.getStreet() + ", "
                                    + Delivery.getCity());

                        } else {

                            AddressInfo.setText(
                                    "Delivery Address: Not recorded");
                        }

                        if (UpdateStatus != null) {

                            NewStatus.setSelectedItem(
                                    CurrentOrder.getOrderStatus());

                            UpdateStatus.setEnabled(
                                    !CurrentOrder.getOrderStatus()
                                            .equals("Cancelled"));
                        }

                        Message.setText("Order found.");

                    } catch (NumberFormatException Ex) {

                        Message.setText("Enter a valid Order ID.");
                    }
                }
            }

            // Manager updates order status
            else if (E.getSource() == UpdateStatus) {

                if (CurrentOrder != null) {

                    String OldStatus = CurrentOrder.getOrderStatus();

                    CurrentOrder.setOrderStatus(
                            NewStatus.getSelectedItem().toString());

                    if (CurrentOrder.saveOrder()) {

                        Status.setText("Order Status: "
                                + CurrentOrder.getOrderStatus());

                        Message.setText("Status updated successfully.");

                    } else {

                        CurrentOrder.setOrderStatus(OldStatus);
                        Message.setText("Could not update status.");
                    }
                }
            }

            // Return to the correct dashboard
            else if (E.getSource() == Back) {

                if (CurrentCart != null) {

                    if (CartForm != null) {

                        CartForm.UpdateCartInformation();
                        CartForm.setVisible(true);

                    } else {

                        ShoppingCartForm Form =
                                new ShoppingCartForm(CurrentCart);

                        Form.setVisible(true);
                    }

                } else if (Auth.getCurrentUser()
                        instanceof RestaurantManager) {

                    RestaurantManagerForm Form =
                            new RestaurantManagerForm(Auth);

                    Form.setVisible(true);

                } else if (Auth.getCurrentUser() instanceof Cashier) {

                    CashierForm Form = new CashierForm(Auth);
                    Form.setVisible(true);

                } else {

                    EmployeeForm Form = new EmployeeForm(Auth);
                    Form.setVisible(true);
                }

                setVisible(false);
            }
        }
    }
}