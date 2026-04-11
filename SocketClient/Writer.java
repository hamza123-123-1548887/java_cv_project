package IHM.SocketClient;

import javax.swing.*;
import java.io.*;
import java.net.Socket;

public class Writer extends Thread {

    // ── original field ───────────────────────────────────────────
    Socket s;

    // ── GUI field (replaces Scanner) ─────────────────────────────
    private JTextField inputField;
    private volatile boolean shouldSend = false;

    public Writer(Socket s, JTextField inputField) {
        this.s          = s;
        this.inputField = inputField;
    }

    // called after the JTextField is built
    public void setInputField(JTextField inputField) {
        this.inputField = inputField;
    }

    // called by Send button / Enter key
    public synchronized void triggerSend() {
        shouldSend = true;
        notify();
    }

    @Override
    public void run() {
        // ── original logic: loop forever and send lines ──────────
        while (true) {
            // wait until the user clicks Send (replaces scanner.nextLine())
            synchronized (this) {
                while (!shouldSend) {
                    try { wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
                }
                shouldSend = false;
            }

            String line = inputField.getText().trim();
            if (line.isEmpty()) continue;

            // ── original: pw.println(line); pw.flush(); ──────────
            try {
                PrintWriter pw = new PrintWriter(s.getOutputStream());
                pw.println(line);
                pw.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            SwingUtilities.invokeLater(() -> inputField.setText(""));
        }
    }
}
