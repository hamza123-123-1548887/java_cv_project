package IHM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.module.ModuleFinder;

public class GestionProfil extends JInternalFrame {
    JLabel nom, prenom, pseudo, help;
    JButton e;
    JTextField n, p, ps;
    JSplitPane jsp;
    JList jl;
    DefaultListModel model;
    JTabbedPane jtp;
    JPanel pn;

    public GestionProfil() {
        super("", true, true, true, true);
        this.setTitle("Gestion de profiles");
        this.setSize(800, 600);
        nom = new JLabel("nom");
        nom.setOpaque(true);

        prenom = new JLabel("prenom");
        prenom.setOpaque(true);
        pseudo = new JLabel("pseudo");
        pseudo.setOpaque(true);
        n = new JTextField();
        p = new JTextField();
        ps = new JTextField();
        n.setPreferredSize(new Dimension(100, 20));
        p.setPreferredSize(new Dimension(100, 20));
        ps.setPreferredSize(new Dimension(100, 20));

        help = new JLabel("help:");
        e = new JButton("Enregiter");
        pn = new JPanel();
        pn.setLayout(new FlowLayout());
        pn.add(nom);
        pn.add(n);
        pn.add(prenom);
        pn.add(p);
        pn.add(pseudo);
        pn.add(ps);
        pn.add(e);
        this.add(pn, BorderLayout.NORTH);
        this.add(help, BorderLayout.SOUTH);



        nom.addMouseListener(new EcouteurLabel(this));
        prenom.addMouseListener(new EcouteurLabel(this));
        pseudo.addMouseListener(new EcouteurLabel(this));

        n.addMouseListener(new EcouteurTextFild(this));
        p.addMouseListener(new EcouteurTextFild(this));
        ps.addMouseListener(new EcouteurTextFild(this));

        jsp = new JSplitPane();
        jl = new JList<>();
        jtp = new JTabbedPane();
        model = new DefaultListModel<>();
        jl.setModel(model);
        jl.setPreferredSize(new Dimension(150, 200));

        jsp.setLeftComponent(jl);
        jsp.setRightComponent(jtp);
        this.add(jsp, BorderLayout.CENTER);

        jl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                super.mouseClicked(e);
                String ps;
                if (e.getClickCount() == 2) {
                    ps = jl.getSelectedValue().toString();
                    Profile fp = new Profile(GestionProfil.this);


                    boolean exit = false;
                    for (int i = 0; i < jtp.getTabCount(); i++) {
                        if (ps.equals(jtp.getTitleAt(i))) {
                            exit = true;
                        }
                    }
                    if (!exit){
                        jtp.addTab(ps, fp);
                    }

                }
                if (e.getButton() == MouseEvent.BUTTON3) {
                    MyPopap pop1 = new MyPopap(GestionProfil.this);
                    pop1.show(jl, e.getX(), e.getY());
                }
            }
        });
        ps.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ajouter();
                }
            }
        });
        e.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouter();
            }
        });
    }

    public void ajouter() {
        boolean existe = false;

        for (int i = 0; i < model.getSize(); i++) {

            existe = (ps.getText().equals(model.getElementAt(i).toString()));
            if (existe)
                break;
        }
        if (!existe) {
            if (n.getText().trim().isEmpty() || p.getText().trim().isEmpty() || GestionProfil.this.ps.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Verifier votre donner (nom/prenom/pseudo)",
                        "ERROR",
                        JOptionPane.ERROR_MESSAGE
                );

            }
            else{
               model.addElement(ps.getText());
               ps.setText("");}
        }
    }
}





