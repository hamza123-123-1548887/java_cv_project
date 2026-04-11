package IHM.Threads;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;

public class FrameAnimation extends JInternalFrame {
    boolean isRunning = false;
    double a = 0,b2, b1 = 200;
    PanelAnimation pa;
    JButton btnstop;
    JButton btnstart;
    int x1 = 10, x2 = 500, x_init = 10, x_fin = 800;
    int y = 200, y_init = 200, y_fin = 100;
    int cond1, cond2 = 10;
    boolean barrive=false;
    Object lock ;
    boolean b1Arrive = false;
    boolean b2Arrive = false;


    public FrameAnimation() {
        super("jeux",true,true,true,true);
        setTitle("Animation");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        btnstop = new JButton("STOP");
        btnstart = new JButton("START");
        JPanel ps = new JPanel();
        ps.add(btnstart);
        ps.add(btnstop);
        this.add(ps, BorderLayout.SOUTH);

        pa = new PanelAnimation();
        this.add(pa);
        lock= new Object();

        Animation a1 = new Animation(1, 1);
        a1.start();
        Animation a2 = new Animation(-1, 2);
        a2.start();


        x_fin = 400;
        y_fin = 80;
        a = (y_fin - y_init) / (double) (x_fin - x_init);
        b1 = y_fin - a * x_fin;
        b2=y_fin +a * x_fin;

        btnstart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isRunning = true;


            }
        });
        btnstop.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                isRunning = false;
            }
        });

//        pa.addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                super.mouseClicked(e);
//                x_fin=e.getX();
//
//                y_fin=e.getY();
//                System.out.println(x_fin+" "+y_fin);
//                x_init=x;
//                a=(y_fin-y_init)/(double)(x_fin-x_init);
//                b=y_fin-a*x_fin;
//
//
//
//            }
//        });
//
    }




    class PanelAnimation extends JPanel {
        int x1 = 10, y1 = 200, x2 = 790, y2 = 200;

        PanelAnimation() {

            this.setBackground(Color.WHITE);

        }

        public void paint(Graphics g) {
            super.paint(g);
            g.setColor(Color.GREEN);
            g.fillOval(x1, (int) (a * x1 + b1), 100, 100);
            g.setFont(new Font(Font.SERIF, Font.BOLD, 14));

            g.setColor(Color.RED);
            g.fillOval(x2, (int) (-a * x2+b2), 100, 100);
            g.setFont(new Font(Font.SERIF, Font.BOLD, 14));

            g.setColor(Color.black);
            int[] xPoints = {400, 500, 450}; // X des 3 points
            int[] yPoints = {50, 50, 150}; // Y des 3 points
            g.fillPolygon(xPoints, yPoints, 3);
        }
    }

    class Animation extends Thread {
        int pas = 10, id;

        public Animation(int signe, int id) {
            this.pas *= signe;

            this.id = id;


        }

        public void run() {
            if (id==2){
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            while (true) {
                System.out.println(isRunning);

                while (isRunning) {

                    if (id == 1) {
                        if (pa.x1< x_fin && pa.x1 >= 10)
                            pa.x1 += pas;
                        else break;
                    } else if (id == 2) {
                        if (pa.x2 >x_fin && pa.x2 <= 790)
                            pa.x2 += pas;
                        else break;
                    }

                    pa.repaint();
                    try {
                        Thread.sleep(20);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                if(id==1){
                    if(pa.x1>=x_fin || pa.x1<10){
                        if(pa.x1==x_fin){
                            synchronized(lock) {
                                while(!barrive){
                                    try {
                                        lock.wait();
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                                barrive = false;
                            }
                        }

                        pas *= -1;
                        pa.x1 += pas;
                    }

                }
                else  if(id==2){
                    if(pa.x2<=x_fin || pa.x2>790){
                        if (pa.x2==x_fin){
                            synchronized(lock){
                                barrive = true;
                                lock.notify();
                            }
                        }
                        if (pa.x2==800){
                            try {
                                Thread.sleep(1200);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }

                        pas *= -1;
                        pa.x2 += pas;
                    }

                }




            }

        }

    }

}


