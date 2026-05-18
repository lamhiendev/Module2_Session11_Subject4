package model;

public abstract class Device {
    int id;
    String name;

    public Device(int id, String name){
        this.id = id;
        this.name = name;
    }
    public abstract void turnOn();
    public abstract void turnOff();
}
