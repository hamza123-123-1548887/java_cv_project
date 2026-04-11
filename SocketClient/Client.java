package IHM.SocketClient;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.Socket;

public class Client extends JFrame {

    // ── GUI components ──────────────────────────────────────────
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JPanel loginPanel;
    private JPanel chatPanel;

    // ── Original fields ─────────────────────────────────────────
    private Socket s;
    private Writer w;
    private Reader r;

    // ── Constructor: builds the window immediately, ID entered later ──
    public Client() {
        buildUI();
    }

    private void buildUI() {
        setTitle("Chat — not connected");
        setSize(480, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bg      = new Color(18, 18, 24);
        Color panel   = new Color(28, 28, 38);
        Color accent  = new Color(99, 102, 241);
        Color textW   = new Color(230, 230, 240);
        Color muted   = new Color(120, 120, 145);
        Color inputBg = new Color(38, 38, 52);
        Color border  = new Color(50, 50, 68);

        JPanel main = new JPanel(new CardLayout());
        main.setBackground(bg);

        // ── LOGIN PANEL (shown first) ─────────────────────────────
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(bg);

        JPanel loginBox = new JPanel(new BorderLayout(0, 12));
        loginBox.setBackground(panel);
        loginBox.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(border, 1, true),
            BorderFactory.createEmptyBorder(28, 28, 28, 28)));
        loginBox.setPreferredSize(new Dimension(300, 160));

        JLabel loginTitle = new JLabel("💬  Join Chat Room");
        loginTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        loginTitle.setForeground(textW);

        JTextField idField = new JTextField();
        idField.setBackground(inputBg);
        idField.setForeground(textW);
        idField.setCaretColor(textW);
        idField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        idField.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(border, 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)));

        JButton joinBtn = new JButton("Connect");
        joinBtn.setBackground(accent);
        joinBtn.setForeground(Color.WHITE);
        joinBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        joinBtn.setFocusPainted(false);
        joinBtn.setBorderPainted(false);
        joinBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        loginBox.add(loginTitle, BorderLayout.NORTH);
        loginBox.add(idField,    BorderLayout.CENTER);
        loginBox.add(joinBtn,    BorderLayout.SOUTH);
        loginPanel.add(loginBox);

        // ── CHAT PANEL (shown after connecting) ───────────────────
        chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBackground(bg);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(panel);
        header.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,border),
            BorderFactory.createEmptyBorder(10,16,10,16)));
        JLabel titleLabel = new JLabel("💬  Chat Room");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(textW);
        JLabel youLabel = new JLabel("");
        youLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        youLabel.setForeground(muted);
        header.add(titleLabel, BorderLayout.WEST);
        header.add(youLabel,   BorderLayout.EAST);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(bg);
        chatArea.setForeground(textW);
        chatArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        chatArea.setMargin(new Insets(10,12,10,12));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(chatArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel inputPanel = new JPanel(new BorderLayout(8,0));
        inputPanel.setBackground(panel);
        inputPanel.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(1,0,0,0,border),
            BorderFactory.createEmptyBorder(12,14,12,14)));

        inputField = new JTextField();
        inputField.setBackground(inputBg);
        inputField.setForeground(textW);
        inputField.setCaretColor(textW);
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        inputField.setBorder(new CompoundBorder(
            BorderFactory.createLineBorder(border,1,true),
            BorderFactory.createEmptyBorder(8,12,8,12)));

        sendButton = new JButton("Send");
        sendButton.setBackground(accent);
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        sendButton.setFocusPainted(false);
        sendButton.setBorderPainted(false);
        sendButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        sendButton.setPreferredSize(new Dimension(80, 38));
        sendButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { sendButton.setBackground(new Color(129,132,255)); }
            public void mouseExited (MouseEvent e) { sendButton.setBackground(accent); }
        });

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        chatPanel.add(header,     BorderLayout.NORTH);
        chatPanel.add(scroll,     BorderLayout.CENTER);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);

        main.add(loginPanel, "login");
        main.add(chatPanel,  "chat");

        setContentPane(main);
        setVisible(true);

        // ── Connect action (triggered whenever the user is ready) ─
        ActionListener connectAction = e -> {
            String clientId = idField.getText().trim();
            if (clientId.isEmpty()) return;
            try {
                // ── original connection logic ─────────────────────
                s = new Socket("127.0.0.1", 9004);
                BufferedReader handshake = new BufferedReader(new InputStreamReader(s.getInputStream()));
                handshake.readLine();               // consume "donner votre id"
                PrintWriter idWriter = new PrintWriter(s.getOutputStream());
                idWriter.println(clientId);
                idWriter.flush();

                // ── original threads ──────────────────────────────
                w = new Writer(s, inputField);
                r = new Reader(s, chatArea);
                w.start();
                r.start();

                // ── switch to chat view ───────────────────────────
                setTitle("Chat — " + clientId);
                youLabel.setText("You: " + clientId + "  ");
                CardLayout cl = (CardLayout) main.getLayout();
                cl.show(main, "chat");
                appendToChat("✅ Connected as [" + clientId + "]. Use @all <msg> or @id <msg>");

                // ── wire Send button now ──────────────────────────
                ActionListener send = ev -> w.triggerSend();
                sendButton.addActionListener(send);
                inputField.addActionListener(send);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(Client.this,
                    "Cannot connect to server.\nMake sure the server is running.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        };

        joinBtn.addActionListener(connectAction);
        idField.addActionListener(connectAction);
    }

    public void appendToChat(String msg) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(msg + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }

    // ── main: just open the window, no dialog ────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Client::new);
    }
}
