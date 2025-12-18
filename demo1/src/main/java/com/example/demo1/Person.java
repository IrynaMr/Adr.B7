package com.example.demo1;

import javafx.beans.property.SimpleStringProperty;

public class Person {
    private SimpleStringProperty PIP = new SimpleStringProperty("");
    private SimpleStringProperty PHONE = new SimpleStringProperty("");

    public Person(String PIP, String PHONE) {
        this.PIP.set(PIP);
        this.PHONE.set(PHONE);
    }


    public Person() {

    }

    public String getPIP(){
        return PIP.get();
    }
    public SimpleStringProperty PIPProperty(){
       return PIP;
    }

    public void setPIP(String PIP){
        this.PIP.set(PIP);
    }

    public String getPHONE(){
        return PHONE.get();
    }
    public SimpleStringProperty PHONEProperty(){
        return PHONE;
    }

    public void setPHONE(String PHONE){
        this.PHONE.set(PHONE);
    }
    @Override
    public String toString(){
        return "Person{"+
                "PIP=" + PIP +
                ", PHONE=" + PHONE +
                '}';
    }

}
