package IHM;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EcouteurTextFild extends MouseAdapter {
    GestionProfil etf;
    EcouteurTextFild(GestionProfil etf){
        this.etf=etf;
    }


    public void mouseExited(MouseEvent e){

        if(e.getSource()==etf.n  ){
            etf.help.setText("HELP");
        }
        else {
            if (e.getSource() == etf.p) {
                etf.help.setText("HELP");
            }
            else{
                if (e.getSource() == etf.ps) {
                    etf.help.setText("HELP");
                }

            }

        }

    }
    public void mouseEntered(MouseEvent e){

        if(e.getSource()==etf.n  ){
            etf.help.setText("donner votre nom");
        }
        else {
            if (e.getSource() == etf.p) {
                etf.help.setText("donner votre prenom");
            }
            else{
                if (e.getSource() == etf.ps) {
                    etf.help.setText("donner le pseusdo");
                }

            }

        }

    }

}
