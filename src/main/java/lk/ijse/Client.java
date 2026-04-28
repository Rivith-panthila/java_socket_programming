package lk.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try {
            Socket remoteSocket= new Socket("127.0.0.1",3000);
            DataOutputStream dataOutputStream=new DataOutputStream(remoteSocket.getOutputStream());
            DataInputStream dataInputStream=new DataInputStream(remoteSocket.getInputStream());

            Scanner scanner=new Scanner(System.in);

            new Thread(()->{
                while(true){
                    try {
                        String message=dataInputStream.readUTF();
                        System.out.println("Server received message :"+message);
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