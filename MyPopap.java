package IHM;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyPopap extends JPopupMenu {



    public MyPopap(GestionProfil gp) {

        JMenuItem supp = new JMenuItem();
        supp.setText("supprimer");
        supp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String ps=gp.jl.getSelectedValue().toString();

                for (int i = gp.jtp.getTabCount()-1; 0<=i; i--) {
                    if (gp.jtp.getTitleAt(i).equals(ps)) {
                        gp.jtp.remove(i);
                    }
                }
                gp.model.remove(gp.jl.getSelectedIndex());
            }
        });
        JMenuItem modif = new JMenuItem();
        modif.setText("modifier");

        JMenuItem supptous = new JMenuItem();
        supptous.setText("suprimer tous");
        supptous.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                gp.model.clear();
                gp.jtp.removeAll();
            }
        });
        this.add(supptous);
        this.add(modif);
        this.add(supp);

    }
}


