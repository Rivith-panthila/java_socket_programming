package lk.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class client {
    public static void main(String[] args) {
        try{

            Socket remoteSocket=new Socket("127.0.0.1",3000);

            Scanner input=new Scanner(System.in);
            System.out.println("enter the message :");
            String msg=input.nextLine();



            remoteSocket.getOutputStream();
            DataOutputStream dataOutputStream=new DataOutputStream(remoteSocket.getOutputStream());
            dataOutputStream.writeUTF(msg);
            dataOutputStream.flush();




            DataInputStream dataInputStream = new DataInputStream(remoteSocket.getInputStream());
            String reply = dataInputStream.readUTF();
            System.out.println("Server reply: " + reply);
            remoteSocket.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
