package IHM.SocketServeur;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class HandleClient extends Thread{
    Socket s;
    public static boolean pret =false;
    public HandleClient(Socket s) {
        this.s = s;
    }
    public void run(){
        String id;
        PrintWriter pw= null;
        try {
            pw=new PrintWriter(s.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        pw.println("donner votre id");
        pw.flush();
        try {
            BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
            id=br.readLine();
            CustomSocket cs=new CustomSocket(id,s);
            SocketsManager.list_of_socket.add(cs);
            System.out.println(id);
            pret=true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
