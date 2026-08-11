import java.util.*;

public class Car extends Vehicle{
    String model;
    Car(String brand,int speed,String model){
        super(brand,speed);
        this.model=model;
    }
    void display(){
        super.display();
        System.out.println("Model: "+model);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter brand of Car: ");
        String b=sc.next();
        System.out.println("Enter speed of Car: ");
        int s=sc.nextInt();
        System.out.println("Enter model of Car: ");
        String m=sc.next();
        Car c=new Car(b,s,m);
        c.display();
    }
}