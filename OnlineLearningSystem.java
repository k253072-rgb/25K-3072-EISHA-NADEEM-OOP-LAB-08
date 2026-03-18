package LabTask08;
interface User{
    void login();
}
class Student implements User{
    public void login(){
        System.out.println("Student logged in");
    }
}
class Instructor implements User{
    public void login(){
        System.out.println("Instructor logged in");
    }
    public void uploadCourse(){
        System.out.println("New course uploaded");
    }
}
public class OnlineLearningSystem {
    public static void main(String[] args){

        User u1 = new Student();
        u1.login();

        User u2 = new Instructor();
        u2.login();

        ((Instructor) u2).uploadCourse();
    }
}
