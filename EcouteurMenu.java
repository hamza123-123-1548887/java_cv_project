package IHM;

import IHM.Threads.FrameAnimation;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.sql.SQLException;

public class EcouteurMenu implements ActionListener {
    Dashboard d;
    public EcouteurMenu(Dashboard d)
    {
        this.d=d;
    }
    public void actionPerformed(ActionEvent e){

        if(e.getSource()==d.flow) {
           FrameFlow f=new FrameFlow();
           f.setVisible(true);
            try {
                f.setSelected(true);
                f.toFront();
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }


            d.desktop.add(f);
        }
        else if(e.getSource()==d.grid)
        {
            FrameGrid fg=new FrameGrid();
            fg.setVisible(true);
            try {
                fg.setSelected(true);
                fg.toFront();// 🔥 IMPORTANT
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }
            d.desktop.add(fg);
        }
        else if(e.getSource()==d.border)
        {
            FrameBorder fb=new FrameBorder();
            fb.setVisible(true);
            try {
                fb.setSelected(true);
                fb.toFront();// 🔥 IMPORTANT
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }
            d.desktop.add(fb);
        }
        else if(e.getSource()==d.cv)
        {
            CurriculumVitae cv =new CurriculumVitae();
            cv.setVisible(true);
            d.desktop.add(cv);
            try {
                cv.setSelected(true);
                cv.toFront();// 🔥 IMPORTANT
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if(e.getSource()==d.gst)
        {
           GestionProfil gs=new GestionProfil();
            gs.setVisible(true);
            d.desktop.add(gs);
            try {
                gs.setSelected(true);
                gs.toFront();// 🔥 IMPORTANT
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }
        }
        else if (e.getSource()==d.et){
            try {
                GestionEtudiant ge=new GestionEtudiant();
                ge.setVisible(true);
                d.desktop.add(ge);
                try {
                    ge.setSelected(true);
                    ge.toFront();
                } catch (PropertyVetoException ex) {
                    throw new RuntimeException(ex);
                }
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }


        }
        else if (e.getSource()==d.jeux){
            FrameAnimation fa=new FrameAnimation();
            fa.setVisible(true);
            d.desktop.add(fa);
            try {
                fa.setSelected(true);
                fa.toFront();// 🔥 IMPORTANT
            } catch (PropertyVetoException ex) {
                throw new RuntimeException(ex);
            }

        }
    }
}
