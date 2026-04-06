package IHM.SocketServeur;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class Reader extends Thread {
    Socket s;
    public Reader(Socket s) throws IOException {
        this.s=s;
    }
    public void run() {
        String msg;
        while(!HandleClient.pret) {
            try {

                        this.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        while (true) {
            BufferedReader br = null;
            try {
                br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            } catch (IOException e) {
                    throw new RuntimeException(e);
            }

            try {
                msg = br.readLine();
                SocketsManager.diffuserMessage(msg);
                System.out.println(msg+" SR");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


        }
    }
}
