package IHM.SocketServeur;


import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    static Socket s;
    public static void main(String[] args) throws IOException {

        System.out.println("starting server..");
        int nbclient = 0;
        try (ServerSocket serveur = new ServerSocket(9003)) {
            System.out.println("server on");
            while (nbclient < 3) {
                try {
                    s = serveur.accept();
                    System.out.println("client connected");
                    HandleClient hc = new HandleClient(s);
                    hc.start();


                    Reader r = new Reader(s);
                    r.start();

                } catch (IOException e) {
                    System.out.println("errur in starting");
                }
                nbclient++;


            }
        }
    }}
