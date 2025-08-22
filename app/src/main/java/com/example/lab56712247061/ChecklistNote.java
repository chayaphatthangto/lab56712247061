package com.example.lab56712247061;

import java.util.List;

public class ChecklistNote extends Note{
    //Attribute
    List<String> itemList;

    //getter method
    public List<String> getItemList() {
        return itemList;
    }
    //setter method
    public void setItemList(List<String> itemList) {
        this.itemList = itemList;
    }
    //method
    @Override
    void display() {
        System.out.println(title);
        System.out.println(itemList);
        System.out.println("Date:" + createdDate);

    }
}
