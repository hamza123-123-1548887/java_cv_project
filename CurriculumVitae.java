package IHM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CurriculumVitae extends JInternalFrame{

    JLabel lb_titre,lb_nom,lb_prenom,lb_email,lb_tel,lb_m,lb_f;
    JTextField tf_nom,tf_prenom,tf_email,tf_tel;
    JTextArea profil,dipl,objc;
    JRadioButton m,f;
    JButton btn_valider ;
    JButton btn_quitter ;
    JPanel mainpanel;
    CurriculumVitae() {
        super("",true,true,true);//pour ajouter  x -  a la frame internel

        this.setTitle("Curriculum Vitae");
        this.setSize(800, 600);
        this.setBackground(Color.RED);
        //this.setLayout(new FlowLayout(FlowLayout.CENTER));
        mainpanel = new JPanel();
        mainpanel.setLayout(new BoxLayout(mainpanel, BoxLayout.Y_AXIS));

       JPanel p0=new JPanel();
       p0.setLayout(new FlowLayout());
       p0.setBackground(Color.gray);
        lb_titre = new JLabel("Curriculum Vitae");
        lb_titre.setForeground(Color.RED);
        lb_titre.setBackground(Color.gray);
        lb_titre.setPreferredSize(new Dimension(800, 50));
        lb_titre.setHorizontalAlignment(JLabel.CENTER);
        lb_titre.setFont(new Font(Font.SERIF, Font.BOLD, 50));
        p0.add(lb_titre);
        mainpanel.add(p0);


        JPanel p1 = new JPanel();
        p1.setLayout(new FlowLayout());
        p1.setPreferredSize(new Dimension(800, 50));
        lb_nom = new JLabel("votre nom");
        lb_nom.setForeground(Color.BLACK);
        lb_nom.setBackground(Color.RED);
        lb_nom.setPreferredSize(new Dimension(80, 50));
        lb_nom.setHorizontalAlignment(JLabel.CENTER);
        p1.add(lb_nom);
        tf_nom = new JTextField();
        tf_nom.setPreferredSize(new Dimension(80, 30));
        p1.add(tf_nom);


        lb_prenom = new JLabel("votre prenom");
        lb_prenom.setForeground(Color.BLACK);
        lb_prenom.setBackground(Color.RED);
        lb_prenom.setPreferredSize(new Dimension(100, 50));
        lb_prenom.setHorizontalAlignment(JLabel.CENTER);
        p1.add(lb_prenom);

        tf_prenom = new JTextField();
        tf_prenom.setPreferredSize(new Dimension(100, 30));
        p1.add(tf_prenom);
        mainpanel.add(p1);

        JPanel p2 = new JPanel();
        p2.setLayout(new FlowLayout(FlowLayout.CENTER));
        p2.setPreferredSize(new Dimension(800, 50));
        lb_email = new JLabel("votre email");
        lb_email.setForeground(Color.BLACK);
        lb_email.setBackground(Color.RED);
        lb_email.setPreferredSize(new Dimension(100, 50));
        lb_email.setHorizontalAlignment(JLabel.CENTER);
        p2.add(lb_email);
        tf_email = new JTextField();
        tf_email.setPreferredSize(new Dimension(100, 30));
        p2.add(tf_email);

        lb_tel = new JLabel("votre telephone");
        lb_tel.setForeground(Color.BLACK);
        lb_tel.setBackground(Color.RED);
        lb_tel.setPreferredSize(new Dimension(100, 50));
        lb_tel.setHorizontalAlignment(JLabel.CENTER);
        p2.add(lb_tel);
        tf_tel = new JTextField();
        tf_tel.setPreferredSize(new Dimension(100, 30));
        p2.add(tf_tel);
        mainpanel.add(p2);

        JPanel p3 = new JPanel();
        p3.setLayout(new FlowLayout(FlowLayout.CENTER));
        p3.setPreferredSize(new Dimension(800, 50));
        lb_m = new JLabel("masculin");
        p3.add(lb_m);
        m = new JRadioButton();
        ButtonGroup group = new ButtonGroup();
        group.add(m);
        p3.add(m);

        lb_f = new JLabel("feminin");
        p3.add(lb_f);
        f = new JRadioButton();
        group.add(f);
        p3.add(f);
        mainpanel.add(p3);
        JPanel choice=new JPanel();
        choice.setLayout(new FlowLayout());
        String[] pays = {
                "pays",
                "France",
                "Allemagne",
                "Espagne",
                "Italie",
                "Maroc",
                "Canada",
                "Japon",
                "Brésil",
                "Tunisie"
        };
        JComboBox<String> comboPays = new JComboBox<>(pays);

        choice.add(comboPays);

        String[] francais = {
                "niveau francais",
                "a1",
                "a2",
                "b1",
                "b2",
                "c1",
                "c2"
        };
        JComboBox<String> comb_fr = new JComboBox<>(francais);

        choice.add(comb_fr);

        String[] anglais = {
                "niveau anglais",
                "a1",
                "a2",
                "b1",
                "b2",
                "c1",
                "c2"
        };
        JComboBox<String> comb_eng = new JComboBox<>(anglais);
        choice.add(comb_eng);
        mainpanel.add(choice);
        JPanel p4 = new JPanel();
        p4.setLayout(new FlowLayout(FlowLayout.CENTER));
        p4.setBackground(Color.gray);
        p4.add(new JLabel("Profil et objectifs"));
        mainpanel.add(p4);
        JPanel prof=new JPanel();
        prof.setLayout(new FlowLayout());
        prof.add(new JLabel("decrivez votre profil"));
        mainpanel.add(prof);
        profil= new JTextArea();
        profil.setPreferredSize(new Dimension(700, 80));
        Mypanel pan_prof=new Mypanel();
        pan_prof.add(profil);
        mainpanel.add(pan_prof);
        Mypanel pobj=new Mypanel();
        pobj.add(new JLabel("quelles sont vos objectifs"));
        mainpanel.add(pobj);
        Mypanel pobjc=new Mypanel();
        objc = new JTextArea();
        objc.setPreferredSize(new Dimension(700, 80));
        pobjc.add(objc);
        mainpanel.add(pobjc);

        JPanel p5 = new JPanel();
        p5.setLayout(new FlowLayout(FlowLayout.CENTER));
        p5.setBackground(Color.gray);
        p5.add(new JLabel("Formations"));
        mainpanel.add(p5);
        JPanel pdipl=new JPanel();
        pdipl.setLayout(new FlowLayout());
        pdipl.add(new JLabel("votre diplome"));
        mainpanel.add(pdipl);
        dipl=new JTextArea();
        dipl.setPreferredSize(new Dimension(300, 20));
        Mypanel pan_dipl=new Mypanel();
        pan_dipl.add(dipl);
        mainpanel.add(pan_dipl);


        JPanel p6=new JPanel();
        p6.setLayout(new FlowLayout());
        btn_valider = new JButton("valider");
        btn_quitter = new JButton("quitter");
        btn_quitter.addActionListener(new EcouteurButton());
        btn_valider.addActionListener(new EcouteurButton());

       p6.add(btn_quitter);
       p6.add(btn_valider);
       mainpanel.add(p6);

        JScrollPane scrollPane = new JScrollPane(mainpanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        this.add(scrollPane);
    }
    class EcouteurButton implements ActionListener{
        @Override
        public  void actionPerformed(ActionEvent e){
            if(e.getSource()==btn_quitter){
                System.exit(0);
            }
            else{

                File f=new File("cv.pdf");
                try {
                    FileWriter fw = new FileWriter(f,false);
                    fw.write("");
                    fw.close();
                    Desktop.getDesktop().open(f);


                }catch (IOException ex){
                    throw new RuntimeException(ex);
                }
            }
        }
    }
        }
        class Mypanel extends JPanel{
    public Mypanel(){
        this.setLayout(new FlowLayout());
    }
        }