package IHM.SocketClient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Writer extends Thread{
    Socket s;

    public Writer(Socket s) {
        this.s = s;
    }

    public void run() {
        while (true) {
            PrintWriter pw;
            Scanner scanner = null;
            scanner = new Scanner(System.in);
            String line = scanner.nextLine();
            try {
                pw = new PrintWriter(s.getOutputStream());

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            pw.println(line);
            pw.flush();

        }
    }
}
