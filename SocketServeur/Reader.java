package IHM.SocketServeur;

import java.io.*;
import java.net.Socket;

public class Reader extends Thread {

    // ── original field ───────────────────────────────────────────
    Socket s;
    private HandleClient hc; // reference to THIS client's HandleClient

    public Reader(Socket s, HandleClient hc) throws IOException {
        this.s  = s;
        this.hc = hc;
    }

    public void run() {
        // ── original logic: wait until THIS client's id is registered ──
        while (!hc.pret) {
            try {
                this.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        BufferedReader br;
        try {
            br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        while (true) {
            try {
                String msg = br.readLine();
                if (msg == null) break; // client disconnected
                SocketsManager.diffuserMessage(msg);

                // replaces: System.out.println(msg + " SR")
                if (Server.getInstance() != null) {
                    Server.getInstance().log("MSG: " + msg);
                } else {
                    System.out.println(msg + " SR");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
