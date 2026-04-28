package lk.ijse;

import java.io.DataOutputStream;
import java.net.Socket;

public class client {
    public static void main(String[] args) {
        try{
            Socket remoteSocket=new Socket("127.0.0.1",3000);
            remoteSocket.getOutputStream();
            DataOutputStream dataOutputStream=new DataOutputStream(remoteSocket.getOutputStream());
            dataOutputStream.writeUTF("hello");
            dataOutputStream.flush();
            remoteSocket.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
