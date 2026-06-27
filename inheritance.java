    //     Vehicle
    //   /         \
    // Car        Bike  
// Start
// Stop
// Fuel type
// Speed 

import java.util.Scanner;

public class inheritance {

    static class Vehicle{

        void run(){
            System.out.println("Vehicle is running");
        }
         void milage(){
            System.out.println("Vehicle milage is 10km/l");
            }
        void stop(){
            System.out.println("Vehicle is Stopping");
        }
    }
    static class Car extends Vehicle{
        void start(){
            System.out.println("Car is Starting");

        }
      void milage(){
            System.out.println("Car milage is 15km/l");
            }
       void stop(){
            System.out.println("Car is Stopping");
        }
    }
    


    static class Bike extends Vehicle{
        void run(){
            System.out.println("Bike is running");
        }
         void milage(){
            System.out.println("Bike milage is 50km/l");
            System.out.println("lord Splender hai chotta Bhai!!");
            }
            void stop(){
            System.out.println("Bike is Stopping");
            }
    }
    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the vehicle type (Car/Bike/Vehicle): ");
       String vehicleType = sc.nextLine();
       
       if(vehicleType.equals("Car")){
        System.out.println("Car is selected");
           Car c = new Car();
            c.start();
            c.milage();
            c.stop();
       }
       else if(vehicleType.equals("Bike")){
        System.out.println("Bike is selected");
        Bike b = new Bike();
         b.run();
         b.milage();
         b.stop();
       }

       else{
        System.out.println("Vehicle is selected");
         Vehicle v = new Vehicle();
          v.run();
          v.milage();
          v.stop();
       }
    
     
   

     

    }
}
