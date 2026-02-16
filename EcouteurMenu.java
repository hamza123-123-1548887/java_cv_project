package IHM;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcouteurMenu implements ActionListener {
    Dashboard d;
    public EcouteurMenu(Dashboard d)
    {
        this.d=d;
    }
    public void actionPerformed(ActionEvent e){
        if(d.desktop.getComponentCount()!=0)
            d.desktop.removeAll();
        if(e.getSource()==d.flow) {
           FrameFlow f=new FrameFlow();
           f.setVisible(true);

           d.desktop.add(f);
        }
        else if(e.getSource()==d.grid)
        {
            FrameGrid fg=new FrameGrid();
            fg.setVisible(true);
            d.desktop.add(fg);
        }
        else if(e.getSource()==d.border)
        {
            FrameBorder fb=new FrameBorder();
            fb.setVisible(true);
            d.desktop.add(fb);
        }
        else if(e.getSource()==d.cv)
        {
            CurriculumVitae cv =new CurriculumVitae();
            cv.setVisible(true);
            d.desktop.add(cv);
        }
        else if(e.getSource()==d.gst)
        {
           GestionProfil gs=new GestionProfil();
            gs.setVisible(true);
            d.desktop.add(gs);
        }
    }
}
