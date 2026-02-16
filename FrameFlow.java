package IHM;

import javax.swing.*;
import java.awt.*;

public class FrameFlow extends JInternalFrame {
    JButton b1,b2,b3,b4,b5;
    public FrameFlow(){
        super("",true,true,true,true);
        this.setTitle("TP");
         this.setSize(800, 600);this.setLayout(new FlowLayout());
          this.setBackground(Color.black);
        b1=new JButton("clic");
        b2=new JButton("clic");
        b3=new JButton("clic");
        b4=new JButton("clic");
        b5=new JButton("clic");
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(b5);
    }
}
