package IHM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Profile extends JPanel {
    JLabel l1;


    public Profile(GestionProfil gp) {
        JPanel p3=new JPanel();


        l1=new JLabel(gp.n.getText()+" "+gp.p.getText());
        l1.setSize(new Dimension(500,100));
        l1.setFont(new Font("Arial", Font.BOLD, 16));


        JLabel ci=new JLabel("Cycle Ingenieur");
        JComboBox<String> comboci=new JComboBox<>(new String [] {"1ere_Cycle","2eme_Cycle","3eme_Cycle"});

        JLabel anner=new JLabel("Anner:");
        JComboBox<String> comboanner=new JComboBox<>(new String [] {"premiere","deuzieme","Troiziemme"});

        String[] langues = {"Français", "English", "Español", "Deutsch", "العربية"};
        ArrayList<String> listlg=new ArrayList<>();
        JComboBox<String> combolangue=new JComboBox<>(langues);
        combolangue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ps=combolangue.getSelectedItem().toString();
                if(!listlg.contains(ps)){
                    JLabel lg=new JLabel(combolangue.getSelectedItem().toString());
                    JPanel l=new JPanel();
                    l.add(lg);
                    l.setPreferredSize(new Dimension(gp.jtp.getWidth(),50));

                    JComboBox<String> level_lg=new JComboBox<>(new String[] {"1","2","3","4","5"});
                    l.add(level_lg);
                    p3.add(l);
                    listlg.add(ps);


                }
            }
        });

        JButton fermer =new JButton("Fermer");

        fermer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gp.jtp.remove(gp.jtp.getSelectedIndex());
            }
        });
        JButton save =new JButton("Save");
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DataProfile.addprofile(Profile.this);
            }
        });

        JPanel p1=new JPanel();
        p1.add(l1);
        p1.setPreferredSize(new Dimension(gp.jtp.getWidth(),100));


        JPanel p2=new JPanel();
        p2.add(combolangue);
        p2.setPreferredSize(new Dimension(gp.jtp.getWidth(),50));


        p3.setPreferredSize(new Dimension(gp.jtp.getWidth(),100));


        JPanel p4=new JPanel();
        p4.add(ci);
        p4.add(comboci);
        p4.setPreferredSize(new Dimension(gp.jtp.getWidth(),50));


        JPanel p5=new JPanel();
        p5.add(anner);
        p5.add(comboanner);
        p5.setPreferredSize(new Dimension(gp.jtp.getWidth(),50));


        this.add(p1);
        this.add(p2);
        this.add(p3);
        this.add(p4);
        this.add(p5);
        this.add(save,BorderLayout.SOUTH);
        this.add(fermer,BorderLayout.SOUTH);







    }

}

