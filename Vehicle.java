public class Vehicle{
    String brand;
    int speed;
    Vehicle(String brand,int speed){
        this.brand=brand;
        this.speed=speed;
    }
    void display(){
        System.out.println("Vehicle Details: ");
        System.out.println("Brand: "+brand);
        System.out.println("Speed: "+speed);
    }
    public static void main(String[] args){

    }
}