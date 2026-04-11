package IHM;

import IHM.Adapter.EtudiantTableModel;
import IHM.Database.EtudiantImplementation;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MyPopap2 extends JPopupMenu {
    public MyPopap2(GestionEtudiant ge) {
        JMenuItem supp = new JMenuItem();
        supp.setText("supprimer");
        supp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int index_row= ge.jtab.getSelectedRow();

                int cin=Integer.parseInt(ge.model.data.get(index_row)[0].toString());
                EtudiantImplementation et=new EtudiantImplementation();
                et.deleteEtudiant(cin);

                String req_selection = "select * from etudient";

                ResultSet newRs = et.selectEtudiant(req_selection);

                EtudiantTableModel newModel = null;
                try {
                    newModel = new EtudiantTableModel(newRs, et);
                } catch (SQLException exc) {
                    throw new RuntimeException(exc);
                }

                ge.jtab.setModel(newModel);
                ge.model = newModel;







            }
        });
        JMenuItem modif = new JMenuItem();
        modif.setText("modifier");



        this.add(modif);
        this.add(supp);
    }
}
