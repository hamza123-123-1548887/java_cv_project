package IHM;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DataProfile {
    public static ArrayList<Profile> data=new ArrayList<>();
    public static void addprofile(Profile p){
        data.add(p);
        p.add(new JLabel(data.get(0).l1.getText()),FlowLayout.LEFT);
}}

