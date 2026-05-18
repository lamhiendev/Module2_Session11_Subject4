package presentation;

import model.*;

public class main_device {
    public static void main(String[] args) {
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1,"Samsung Galaxy S10");
        devices[1] = new Laptop(2,"ROG STRIX");
        devices[2] = new Television(3,"Sony");
        for(Device device : devices){
            device.turnOn();
            device.turnOff();
            if(device instanceof Connectable){
                ((Connectable) device).connectWifi();
            }
            if(device instanceof Chargeable){
                ((Chargeable) device).charge();
            }
            System.out.println("------------------------------------");
        }
    }
}
