/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package network;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import storage.ErrorHandler;

public class OrderServer {

    public void startServer(ServerSocket MyServerSocket,
                            String message) {

        try {
            Socket ClientSocket = MyServerSocket.accept();

            OutputStream os = ClientSocket.getOutputStream();

            PrintWriter pw = new PrintWriter(os, true);

            pw.write(message);

            pw.close();
            ClientSocket.close();
            MyServerSocket.close();

        } catch (IOException ex) {

            try {
                MyServerSocket.close();
            } catch (IOException e) {
            }
        }
    }

    public boolean startServerInBackground(String message) {

        try {
            ServerSocket MyServerSocket = new ServerSocket(5000);

            Runnable serverTask = new Runnable() {

                @Override
                public void run() {
                    startServer(MyServerSocket, message);
                }
            };

            Thread serverThread = new Thread(serverTask);
            serverThread.start();

            return true;

        } catch (IOException ex) {
            return false;
        }
    }
}