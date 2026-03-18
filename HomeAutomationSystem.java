package LabTask08;

interface SmartDevice{
    void turnOn();
    void turnOff();
}
class SmartLight implements SmartDevice{
    public void turnOn(){
        System.out.println("Smart Light turning on");
    }
    public void turnOff(){
        System.out.println("Smart Light turning off");
    }
}
class SmartFan implements SmartDevice{
    public void turnOn(){
        System.out.println("Smart Fan turning on");
    }
    public void turnOff(){
        System.out.println("Smart Fan turning off");
    }
}

public class HomeAutomationSystem {
    public static void main(String[] args){
        SmartDevice s1 = new SmartLight();
        s1.turnOn();
        s1.turnOff();
        SmartDevice s2 = new SmartFan();
        s2.turnOn();
        s2.turnOff();
    }
}
