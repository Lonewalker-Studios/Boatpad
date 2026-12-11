package com.lonewalkerstudios.boatpad;
import javax.swing.*;
public class Main {
    JFrame window;
    String title = "Boatpad";
    int width = 800;
    int height = 600;
static void main(String[] args){
 new Main();
}
public Main(){
    createWindow();
    window.setVisible(true);
}
public void createWindow(){
    window = new JFrame(title);
    window.setSize(width, height);
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
}