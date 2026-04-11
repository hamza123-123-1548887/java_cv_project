package IHM.SocketServeur;

import java.io.*;
import java.net.Socket;

public class HandleClient extends Thread {

    // ── original fields ──────────────────────────────────────────
    Socket s;
    // pret is now per-instance (not static) so each client has its own flag
    public volatile boolean pret = false;

    public HandleClient(Socket s) {
        this.s = s;
    }

    public void run() {
        // ── original logic ────────────────────────────────────────
        String id;
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(s.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        pw.println("donner votre id");
        pw.flush();
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            id = br.readLine();
            CustomSocket cs = new CustomSocket(id, s);
            SocketsManager.list_of_socket.add(cs);

            // replaces: System.out.println(id)
            if (Server.getInstance() != null) {
                Server.getInstance().log(id + " joined");
                Server.getInstance().addClient(id);
            }

            pret = true;  // only THIS client is ready
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
