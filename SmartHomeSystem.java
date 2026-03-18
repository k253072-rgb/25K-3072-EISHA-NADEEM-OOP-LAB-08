package LabTask08;

abstract class Appliance{
    abstract void start();
}

interface RemoteControl{
    void controlRemotely();
}

class SmartWashingMachine extends Appliance implements RemoteControl{
    public void start(){
        System.out.println("Washing Machine started working");
    }
    public void controlRemotely(){
        System.out.println("Washing Machine controlled remotely");
    }
}
public class SmartHomeSystem {
    public static void main(String[] args){
        SmartWashingMachine s1 = new SmartWashingMachine();
        s1.start();
        s1.controlRemotely();
    }
}
