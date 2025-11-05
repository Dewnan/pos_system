package me.dewnan.pos.model;

public class Customer {
    private String name;
    private int nic;
    private String address;
    private int contactNumber;

    public Customer (int nic, String name, String address, int contactNumber){
        this.nic = nic;
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    //getters
    public int getNic(){
        return nic;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public int getContactNumber(){
        return contactNumber;
    }

    @Override
    public String toString(){
        return nic + " - " + name + " - " + address + " - " + contactNumber;
    }
}

