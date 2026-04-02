package IHM.SocketClient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Socket s=new Socket("127.0.0.1",9003);
            System.out.println("i am client i am connected to the serveur");
            Writer w=new Writer(s);
            w.start();
            Reader r=new Reader(s);
            r.start();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
