package com.lonewalkerstudios.boatpad;

public class File {
    Main main;
    public File(Main main){
        this.main = main;
    }
    public void newFile(){
        main.textArea.setText("");
        main.window.setTitle("New - " + main.title);
    }
    
}
