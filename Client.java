import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.io.*;
import java.net.*;

public class Client {
    // public static ByteBuffer StrToByte(String str)
    // {
    // ByteBuffer bb = (Byte) 55;
    // for (int i=0;i<str.length();i++) {

    // bb.get((byte)str.charAt(i));
    // }
    // return bb;
    // }
    public static void main(String[] args) {
       

        try {
            Socket soc = new Socket("localhost", 6666);
            ObjectOutputStream oos = new ObjectOutputStream(soc.getOutputStream());
            oos.writeUTF("hi i am varun mangwani(british accent)");
            oos.flush();
            oos.close();
            soc.close();
        } catch (Exception e) {
            System.err.println("Mewwwww");
        }
    }
}
