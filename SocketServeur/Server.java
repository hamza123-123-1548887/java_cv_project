package IHM.SocketServeur;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server extends JFrame {

    // ── original field ───────────────────────────────────────────
    static Socket s;

    // ── GUI components ───────────────────────────────────────────
    private JTextArea logArea;
    private DefaultListModel<String> clientModel;
    private static Server instance;

    // ── Constructor: builds window then runs original server loop ─
    public Server() {
        instance = this;
        buildUI();

        // ── original server logic runs in a background thread ────
        new Thread(() -> {
            log("starting server..");
            int nbclient = 0;
            try (ServerSocket serveur = new ServerSocket(9004)) {
                log("server on");
                while (nbclient < 3) {
                    try {
                        s = serveur.accept();
                        log("client connected");
                        HandleClient hc = new HandleClient(s);
                        hc.start();

                        Reader r = new Reader(s, hc); // pass hc so Reader waits for THIS client's pret
                        r.start();

                    } catch (IOException e) {
                        log("errur in starting");
                    }
                    nbclient++;
                }
            } catch (IOException e) {
                log("ERROR: " + e.getMessage());
            }
        }).start();
    }

    private void buildUI() {
        setTitle("Chat Server — Port 9003");
        setSize(520, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color bg     = new Color(18, 18, 24);
        Color panel  = new Color(28, 28, 38);
        Color accent = new Color(52, 211, 153);
        Color textW  = new Color(230, 230, 240);
        Color muted  = new Color(120, 120, 145);
        Color border = new Color(50, 50, 68);
        Color logBg  = new Color(12, 12, 18);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(bg);

        // header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(panel);
        header.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,border),
            BorderFactory.createEmptyBorder(10,16,10,16)));
        JLabel title = new JLabel("🖥  Server Monitor");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(textW);
        JLabel status = new JLabel("● RUNNING");
        status.setFont(new Font("SansSerif", Font.BOLD, 12));
        status.setForeground(accent);
        header.add(title,  BorderLayout.WEST);
        header.add(status, BorderLayout.EAST);

        // split: log | client list
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(310);
        split.setDividerSize(1);
        split.setBorder(null);

        // log area
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(logBg);
        logArea.setForeground(new Color(160, 210, 160));
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setMargin(new Insets(10,12,10,12));
        logArea.setLineWrap(true);
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBackground(logBg);
        JLabel logTitle = new JLabel("  Server Log");
        logTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        logTitle.setForeground(muted);
        logTitle.setBackground(panel);
        logTitle.setOpaque(true);
        logTitle.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,border),
            BorderFactory.createEmptyBorder(6,12,6,12)));
        logPanel.add(logTitle,  BorderLayout.NORTH);
        logPanel.add(logScroll, BorderLayout.CENTER);

        // client list
        clientModel = new DefaultListModel<>();
        JList<String> clientList = new JList<>(clientModel);
        clientList.setBackground(bg);
        clientList.setForeground(textW);
        clientList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        clientList.setFixedCellHeight(36);
        clientList.setCellRenderer((list, value, idx, sel, focus) -> {
            JLabel lbl = new JLabel("  🟢  " + value);
            lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
            lbl.setForeground(textW);
            lbl.setBackground(sel ? new Color(40,40,60) : panel);
            lbl.setOpaque(true);
            lbl.setBorder(BorderFactory.createMatteBorder(0,0,1,0,border));
            return lbl;
        });
        JScrollPane listScroll = new JScrollPane(clientList);
        listScroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBackground(bg);
        JLabel listTitle = new JLabel("  Connected Clients");
        listTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        listTitle.setForeground(muted);
        listTitle.setBackground(panel);
        listTitle.setOpaque(true);
        listTitle.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0,border),
            BorderFactory.createEmptyBorder(6,12,6,12)));
        listPanel.add(listTitle,  BorderLayout.NORTH);
        listPanel.add(listScroll, BorderLayout.CENTER);

        split.setLeftComponent(logPanel);
        split.setRightComponent(listPanel);

        // status bar
        JLabel bar = new JLabel("  Listening on port 9003  |  Max 3 clients");
        bar.setFont(new Font("SansSerif", Font.PLAIN, 11));
        bar.setForeground(muted);
        bar.setBackground(panel);
        bar.setOpaque(true);
        bar.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(1,0,0,0,border),
            BorderFactory.createEmptyBorder(6,12,6,12)));

        main.add(header, BorderLayout.NORTH);
        main.add(split,  BorderLayout.CENTER);
        main.add(bar,    BorderLayout.SOUTH);

        setContentPane(main);
        setVisible(true);
    }

    // ── helpers called by HandleClient and Reader ─────────────────
    public void log(String msg) {
        // replaces System.out.println in the original server
        SwingUtilities.invokeLater(() -> {
            String time = java.time.LocalTime.now().toString().substring(0,8);
            logArea.append("[" + time + "] " + msg + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }

    public void addClient(String id) {
        SwingUtilities.invokeLater(() -> clientModel.addElement(id));
    }

    public static Server getInstance() { return instance; }

    // ── main ──────────────────────────────────────────────────────
    public static void main(String[] args) throws IOException {
        SwingUtilities.invokeLater(Server::new);
    }
}
