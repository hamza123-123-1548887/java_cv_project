package IHM;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class EcouteurLabel extends MouseAdapter {
     GestionProfil ec;
    EcouteurLabel(GestionProfil ec){
        this.ec=ec;
    }


   public void mouseEntered(MouseEvent e){

           if(e.getSource()==ec.nom ){
               ec.nom.setBackground(Color.GREEN);
           }
           else {
               if (e.getSource() == ec.prenom) {
                   ec.prenom.setBackground(Color.GREEN);
               }
               else{
                   if (e.getSource() == ec.pseudo) {
                       ec.pseudo.setBackground(Color.GREEN);
                   }

               }

           }

       }








    @Override
    public void mouseExited(MouseEvent e) {
        if(e.getSource()==ec.nom  ){
            ec.nom.setBackground(Color.WHITE);
        }
        else {
            if (e.getSource() == ec.prenom) {
                ec.prenom.setBackground(Color.WHITE);
            }
            else{
                if (e.getSource() == ec.pseudo) {
                    ec.pseudo.setBackground(Color.WHITE);
                }

            }

        }

    }

    }

