package IHM;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame {

    JMenuBar menuBar;
    JMenu tp1,tp2;
    JMenuItem flow,border,grid,cv,gst;
    JDesktopPane desktop;
    public Dashboard(){
        this.setTitle("ŤP JAVA");
        this.setSize(800, 600);
        this.setBackground(Color.black);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuBar=new JMenuBar();
        tp1=new JMenu();
        tp2=new JMenu();
        grid=new JMenuItem();
        flow=new JMenuItem();
        border=new JMenuItem();
        cv=new JMenuItem();
        gst=new JMenuItem();

        grid.setText("grid");
        flow.setText("flow");
        border.setText("border");
        cv.setText("curriculum vitae");
        gst.setText("gestion de profils");
        tp1.setText("tp1");

        grid.addActionListener(new EcouteurMenu(this));
        flow.addActionListener(new EcouteurMenu(this));
        border.addActionListener(new EcouteurMenu(this));
        cv.addActionListener(new EcouteurMenu(this));
        gst.addActionListener(new EcouteurMenu(this));
        tp1.add(grid);
        tp1.add(flow);
        tp1.add(border);

        tp2.setText("tp2");
        tp2.add(cv);
        tp2.add(gst);
        menuBar.add(tp1);
        menuBar.add(tp2);
        this.setJMenuBar(menuBar);

        desktop=new JDesktopPane();

        this.add(desktop);


    }

}
