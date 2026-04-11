package IHM;

import IHM.Database.ProfileImplementation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class Profile extends JPanel {



     JLabel l1;
     JPanel p3;

     HashMap<String, Integer> listlg = new HashMap<>();

     JComboBox<String> comboci;
     JComboBox<String> comboanner;

     JRadioButton anner1;
     JRadioButton anner2;
     JRadioButton anner3;

     JButton save;
     JButton fermer;

     GestionProfil gp;

    // ==============================

    public Profile(GestionProfil gp) {

        this.gp = gp;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // ================== NOM PRENOM ==================
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        l1 = new JLabel(gp.n.getText() + " " + gp.p.getText());
        l1.setFont(new Font("Arial", Font.BOLD, 18));
        p1.add(l1);

        // ================== LANGUES ==================
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        String[] langues = {"Français", "English", "Español", "Deutsch", "العربية"};
        JComboBox<String> combolangue = new JComboBox<>(langues);

        p2.add(new JLabel("Ajouter Langue : "));
        p2.add(combolangue);

        p3 = new JPanel();
        p3.setLayout(new BoxLayout(p3, BoxLayout.Y_AXIS));

        JScrollPane scrollLangues = new JScrollPane(p3);
        scrollLangues.setPreferredSize(new Dimension(400, 150));

        // Action ajouter langue
        combolangue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String selectedLangue = combolangue.getSelectedItem().toString();

                if (!listlg.containsKey(selectedLangue)) {

                    JPanel ligneLangue = new JPanel(new FlowLayout(FlowLayout.LEFT));

                    JLabel lg = new JLabel(selectedLangue);

                    JComboBox<String> level_lg =
                            new JComboBox<>(new String[]{"1", "2", "3", "4", "5"});

                    ligneLangue.add(lg);
                    ligneLangue.add(new JLabel("Niveau: "));
                    ligneLangue.add(level_lg);

                    p3.add(ligneLangue);

                    // Valeur par défaut
                    listlg.put(selectedLangue, 1);

                    // Mise à jour automatique du niveau
                    level_lg.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            int niveau = Integer.parseInt(level_lg.getSelectedItem().toString());
                            listlg.put(selectedLangue, niveau);
                        }
                    });

                    p3.revalidate();
                    p3.repaint();
                }
            }
        });

        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel ci = new JLabel("Cycle Ingenieur:");
        comboci = new JComboBox<>(new String[]{"1ere_Cycle", "2eme_Cycle", "3eme_Cycle"});

        p4.add(ci);
        p4.add(comboci);


        JPanel p5 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel anner = new JLabel("Année:");
        comboanner = new JComboBox<>(new String[]{"Premiere", "Deuxieme", "Troisieme"});

        p5.add(anner);
        p5.add(comboanner);


        JPanel p6 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        anner1 = new JRadioButton("1");
        anner2 = new JRadioButton("2");
        anner3 = new JRadioButton("3");

        ButtonGroup g_anner = new ButtonGroup();
        g_anner.add(anner1);
        g_anner.add(anner2);
        g_anner.add(anner3);

        p6.add(new JLabel("Semestre: "));
        p6.add(anner1);
        p6.add(anner2);
        p6.add(anner3);


        JPanel pButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        save = new JButton("Save");
        fermer = new JButton("Fermer");

        pButtons.add(save);
        pButtons.add(fermer);

        fermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gp.jtp.remove(gp.jtp.getSelectedIndex());
            }
        });

        this.add(p1);
        this.add(p2);
        this.add(scrollLangues);
        this.add(p4);
        this.add(p5);
        this.add(p6);
        this.add(pButtons);
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ProfileImplementation p=new ProfileImplementation();
                p.insertProfil(Profile.this);

            }
        });
    }


    public String getNom() {
        return gp.n.getText();
    }

    public String getPrenom() {
        return gp.p.getText();
    }

    public String getPseudo() {
        return gp.ps.getText();
    }

    public String getCycle() {
        return comboci.getSelectedItem().toString();
    }

    public String getAnnee() {
        return comboanner.getSelectedItem().toString();
    }

    public String getSemestre() {
        if (anner1.isSelected()) return "1";
        if (anner2.isSelected()) return "2";
        if (anner3.isSelected()) return "3";
        return "";
    }

    public HashMap<String, Integer> getLangues() {
        return listlg;
    }



    public void setCycle(String cycle) {
        comboci.setSelectedItem(cycle);
    }

    public void setAnnee(String annee) {
        comboanner.setSelectedItem(annee);
    }

    public void setSemestre(String semestre) {
        if (semestre.equals("1")) anner1.setSelected(true);
        if (semestre.equals("2")) anner2.setSelected(true);
        if (semestre.equals("3")) anner3.setSelected(true);
    }

}