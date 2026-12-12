package com.lonewalkerstudios.boatpad;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class Main implements ActionListener {
    JFrame window;
    JTextArea textArea;
    JScrollPane scrollPane;
    JMenuBar menuBar;
    JMenu menuFile, menuEdit, menuFormat, menuColor;
    JMenuItem itemNew, itemOpen, itemSave, itemSaveAs, itemQuit;
    File file = new File(this);
    String title = "Boatpad";
    int width = 800;
    int height = 600;

    static void main(String[] args){
 new Main();
}
public Main(){
    createWindow();
    createTextArea();
    createMenuBar();
    createFileMenu();
    window.setVisible(true);
}
public void createWindow(){
    window = new JFrame(title);
    window.setSize(width, height);
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    URL icon = Main.class.getResource("/icon.png");
    if (icon != null) {
        ImageIcon imageIcon = new ImageIcon(icon);
        window.setIconImage(imageIcon.getImage());
    }
}
public void createTextArea(){
    textArea = new JTextArea();
    scrollPane = new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    scrollPane.setBorder(BorderFactory.createEmptyBorder());
    window.add(scrollPane);
}
public void createMenuBar(){
    menuBar = new JMenuBar();
    window.setJMenuBar(menuBar);
    menuFile = new JMenu("File");
    menuEdit = new JMenu("Edit");
    menuFormat = new JMenu("Format");
    menuColor = new JMenu("Color");
    menuBar.add(menuFile);
    menuBar.add(menuEdit);
    menuBar.add(menuFormat);
    menuBar.add(menuColor);
}
public void createFileMenu(){
        itemNew = new JMenuItem("New");
        itemNew.addActionListener(this);
        itemNew.setActionCommand("New");
        menuFile.add(itemNew);
    itemOpen = new JMenuItem("Open");
    menuFile.add(itemOpen);
    itemSave = new JMenuItem("Save");
    menuFile.add(itemSave);
    itemSaveAs = new JMenuItem("Save As");
    menuFile.add(itemSaveAs);
    itemQuit = new JMenuItem("Quit");
    menuFile.add(itemQuit);
}

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch(command){
            case "New":
               file.newFile();
               break;
        }
    }
}