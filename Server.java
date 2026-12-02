import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6666);

            System.out.println("Server waiting...");

            Socket soc = ss.accept();

           ObjectInputStream ois = new ObjectInputStream(soc.getInputStream());

            String str = (String)ois.readUTF();

            System.out.println("Data is: " + str);

            ois.close();
            soc.close();
            ss.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}