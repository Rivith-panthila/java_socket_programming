package lk.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(3000);
            System.out.println("Server started on port 3000");
            Socket localSocket=serverSocket.accept();
            System.out.println("Accepted connection from:"+localSocket.getRemoteSocketAddress());
            DataInputStream dataInputStream=new DataInputStream(localSocket.getInputStream());
            DataOutputStream dataOutputStream=new DataOutputStream(localSocket.getOutputStream());
            Scanner scanner=new Scanner(System.in);
            new Thread(()->{
                while(true){
                    try {
                        String message=dataInputStream.readUTF();
                        System.out.println("Client received message : "+message);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }).start();
            while(true){
                String msg=scanner.nextLine();
                dataOutputStream.writeUTF(msg);
                dataOutputStream.flush();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}