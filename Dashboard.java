package IHM;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Date;

public class Dashboard extends JFrame {
    int x=10,y=200;
    PanelAnimation pa;
    JMenuBar menuBar;
    JMenu tp1,tp2,tp3,tp4;
    JMenuItem flow,border,grid,cv,gst,et,jeux;
    JDesktopPane desktop;
    public Dashboard(){
        this.setTitle("ŤP JAVA");
        this.setSize(900, 800);
        this.setBackground(Color.black);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuBar=new JMenuBar();
        tp1=new JMenu();
        tp2=new JMenu();
        tp3=new JMenu();
        tp4=new JMenu();

        grid=new JMenuItem();
        flow=new JMenuItem();
        border=new JMenuItem();
        cv=new JMenuItem();
        gst=new JMenuItem();
        et=new JMenuItem();
        jeux=new JMenuItem();

        grid.setText("grid");
        flow.setText("flow");
        border.setText("border");
        cv.setText("curriculum vitae");
        gst.setText("gestion de profils");
        et.setText("Gestion Etudiant");
        jeux.setText("jeux");

        desktop=new JDesktopPane();
        grid.addActionListener(new EcouteurMenu(this));
        flow.addActionListener(new EcouteurMenu(this));
        border.addActionListener(new EcouteurMenu(this));
        cv.addActionListener(new EcouteurMenu(this));
        gst.addActionListener(new EcouteurMenu(this));
        et.addActionListener(new EcouteurMenu(this));
        jeux.addActionListener(new EcouteurMenu(this));

        tp1.setText("tp1");
        tp1.add(grid);
        tp1.add(flow);
        tp1.add(border);

        tp2.setText("tp2");
        tp2.add(cv);
        tp2.add(gst);

        tp3.setText("tp3");
        tp3.add(et);

        tp4.setText("tp4");
        tp4.add(jeux);

        menuBar.add(tp1);
        menuBar.add(tp2);
        menuBar.add(tp3);
        menuBar.add(tp4);

        this.setJMenuBar(menuBar);
        pa=new PanelAnimation();
        pa.setBounds(0, 0, 800, 600);
        Animation a1=new Animation();
        a1.start();
        desktop.add(pa);


        this.setContentPane(desktop);




    }
    class PanelAnimation extends JPanel{
        PanelAnimation(){
            this.setBackground(Color.WHITE);
        }
        public void paint(Graphics g){
            super.paint(g);
            g.setColor(Color.GREEN);
            int y = 200 + (int)(50 * Math.sin(x * 0.05));
            g.setFont(new Font(Font.SERIF,Font.BOLD,14));
            g.drawString(new Date().toLocaleString(),x,y);
        }
    }
    class Animation extends Thread{
        int pas=1;
        public void run(){
            while(true){
                while ( x <desktop.getWidth() ) {
                    x+=pas;
                    pa.repaint();
                    try {
                        Thread.sleep(20);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                x=-150;
                }

            }

        }

}
