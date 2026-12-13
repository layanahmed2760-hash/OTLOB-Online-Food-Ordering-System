/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import storage.ErrorHandler;

public class OrderClient {

    public String receiveMessage() {

        String ServerMessage = "";

        try {
            Socket MySocket = new Socket("127.0.0.1", 5000);

            InputStream is = MySocket.getInputStream();

            BufferedReader br =
                    new BufferedReader(new InputStreamReader(is));

            ServerMessage = br.readLine();

            br.close();
            MySocket.close();

            if (ServerMessage == null) {
                ServerMessage = ErrorHandler.operationError();
            }

        } catch (IOException ex) {

            ServerMessage = ErrorHandler.operationError();
        }

        return ServerMessage;
    }
}