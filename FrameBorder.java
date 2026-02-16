package IHM;

import javax.swing.*;
import java.awt.*;

public class FrameBorder extends JInternalFrame
{

    JPanel ps;
    JButton b1,b2,b3,b4,b5,b6;
    public FrameBorder(){
        super("",true,true,true,true);

        this.setTitle("TP");
        this.setSize(800, 600);
        this.setLayout(new BorderLayout());
        this.setBackground(Color.black);
        b1=new JButton("clic");
        b2=new JButton("clic");
        b3=new JButton("clic");
        b4=new JButton("clic");
        b5=new JButton("clic");
        b6=new JButton("clic");
        this.add(b1,BorderLayout.NORTH);
        this.add(b2,BorderLayout.WEST);
        this.add(b3,BorderLayout.CENTER);
        this.add(b4,BorderLayout.EAST);
        ps=new JPanel();
        ps.setLayout(new FlowLayout());
        ps.add(b5);
        ps.add(b6);
        this.add(ps,BorderLayout.SOUTH);
    }
}
