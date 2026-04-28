package lk.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class server {
    public static void main(String[] args) {

        try{
            ServerSocket serverSocket=new ServerSocket(3000);
            System.out.println("server started on port 3000");

            Socket localSocket=serverSocket.accept();
            System.out.println("accept connection from :" + localSocket.getRemoteSocketAddress());

            DataInputStream dataInputStream=new DataInputStream(localSocket.getInputStream());
            String message=dataInputStream.readUTF();
            System.out.println("client recived message :"+ message);




            DataOutputStream dataOutputStream = new DataOutputStream(localSocket.getOutputStream());
            dataOutputStream.writeUTF("message eka awa ✔");
            dataOutputStream.flush();
            dataOutputStream.close();




        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}