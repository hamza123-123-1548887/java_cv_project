package IHM;

import IHM.Adapter.EtudiantTableModel;
import IHM.Database.EtudiantImplementation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.SQLException;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class GestionEtudiant extends JInternalFrame {
    JTable jtab;
    EtudiantTableModel model;


    public GestionEtudiant() throws SQLException {
        super("Gestion Profile",true,true,true,true);
        this.setSize(800,600);
        String req_selection = "select * from etudient";
        EtudiantImplementation et=new EtudiantImplementation();
        ResultSet rs=et.selectEtudiant(req_selection);

        model =new EtudiantTableModel(rs,et);

        jtab=new JTable(model);
        jtab.setVisible(true);
        jtab.setPreferredSize(new Dimension(400,300));
        this.add(new JScrollPane(jtab));

        JPanel p1=new JPanel();
        JLabel cin=new JLabel("cin");
        JTextArea tcin=new JTextArea();
        tcin.setPreferredSize(new Dimension(50,30));

        JLabel nom=new JLabel("nom");
        JTextArea tnom=new JTextArea();
        tnom.setPreferredSize(new Dimension(50,30));

        JLabel prenom=new JLabel("prenom");
        JTextArea tprenom=new JTextArea();
        tprenom.setPreferredSize(new Dimension(50,30));

        JLabel Moyenne =new JLabel("Moyenne");
        JTextArea tMoyenne=new JTextArea();
        tMoyenne.setPreferredSize(new Dimension(50,30));

        JButton ajouter=new JButton();
        ajouter.setText("ajouter");
        ajouter.setPreferredSize(new Dimension(50,30));



        p1.add(cin);
        p1.add(tcin);
        p1.add(nom);
        p1.add(tnom);
        p1.add(prenom);
        p1.add(tprenom);
        p1.add(Moyenne);
        p1.add(tMoyenne);
        p1.add(ajouter);
        this.add(p1,BorderLayout.NORTH);
        ajouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EtudiantImplementation a1=new EtudiantImplementation();
                a1.insertEtudiant(Integer.parseInt(tcin.getText()),tnom.getText(),tprenom.getText(),Integer.parseInt(tMoyenne.getText()));

                String req_selection = "select * from etudient";
                EtudiantImplementation et = new EtudiantImplementation();
                ResultSet newRs = et.selectEtudiant(req_selection);

                EtudiantTableModel newModel = null;
                try {
                    newModel = new EtudiantTableModel(newRs, et);
                } catch (SQLException exc) {
                    throw new RuntimeException(exc);
                }

                jtab.setModel(newModel);
                model = newModel;

                tcin.setText("");
                tnom.setText("");
                tprenom.setText("");
                tMoyenne.setText("");



            }
        });
        jtab.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if (e.getButton() == MouseEvent.BUTTON3) {
                    MyPopap2 pop2 = new MyPopap2(GestionEtudiant.this);
                    pop2.show(jtab, e.getX(), e.getY());
                }
            }
        });




    }

}
