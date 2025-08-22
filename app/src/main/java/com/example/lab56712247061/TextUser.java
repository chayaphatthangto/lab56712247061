package com.example.lab56712247061;

public class TextUser extends User {
    //Attribute
    private String textName;
    //getter method
    public String getTextName() {
        return Name;
    }
    //setter method
    public void setTextName(String newName) {
        this.textName = newName;
    }
    //Method
    public String getSummary(){
        return Name+":("+Birthday+")";
    }
}
