package IHM.SocketClient;

import javax.swing.*;
import java.io.*;
import java.net.Socket;

public class Reader extends Thread {

    // ── original field ───────────────────────────────────────────
    Socket s;

    // ── GUI field (replaces System.out) ──────────────────────────
    private JTextArea chatArea;

    public Reader(Socket s, JTextArea chatArea) throws IOException {
        this.s        = s;
        this.chatArea = chatArea;
    }

    // called after chatArea is built
    public void setChatArea(JTextArea chatArea) {
        this.chatArea = chatArea;
    }

    @Override
    public void run() {
        // ── original logic: loop forever and read lines ──────────
        BufferedReader br;
        try {
            br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        while (true) {
            String line;
            try {
                line = br.readLine();           // original: br.readLine()
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            // ── original: System.out.println(line) ───────────────
            final String msg = line;
            SwingUtilities.invokeLater(() -> {
                if (chatArea != null && msg != null) {
                    chatArea.append("📨 " + msg + "\n");
                    chatArea.setCaretPosition(chatArea.getDocument().getLength());
                }
            });
        }
    }
}
