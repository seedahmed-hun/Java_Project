package mySystem.Exercise;

import java.util.Scanner;
import mySystem.Exercise.Bilkes;
import mySystem.Exercise.Cars;
import mySystem.Exercise.Engine;
import mySystem.Exercise.Vehicle;


public class Fpro {

  public static void main(String[] args) {
  //Name : Sayed Ahmed Omer Mohamed Ahmed 
  //No : 11359955
  //Cs
        
        Scanner s = new Scanner(System.in);
        
        Vehicle MyCar = new Cars();
        Vehicle MyBilke = new Bilkes();
        Vehicle MyTruck = new Trucks();
        Engine Fu_engine = new FuelEngine();
        Engine ric_engine = new ElectricEngine();
        
        MyCar.drive();
        String name = s.nextLine();
        MyCar.getName(name);
        int year = s.nextInt();
        MyCar.getYear(year);
        
        
        //use 'sout' to print out 
        System.out.println(MyCar.ModelName());
        System.out.println(MyCar.VehicleYear());
        try {
        
        //You need inter engine inside 
        MyCar.start(Fu_engine);
        MyCar.stop(Fu_engine);
        }
        
        //protect your code youse 'catch'
        catch(NullPointerException e){
          System.out.println("ERROR the pointer was null!");
        }
        
        MyBilke.drive();
        MyBilke.getName("lore");
        MyBilke.getYear(1990);
        System.out.println(MyBilke.ModelName());
        System.out.println(MyBilke.VehicleYear());
        
        printInfo1(MyCar);
        printInfo2(MyBilke);
        
        //you don't want forget a loop
        
        s.close();
  }
  public static void printInfo2(Vehicle s){
  System.out.println("The Model is : "+s.ModelName());
  System.out.println("The Year: "+s.VehicleYear());
  
}
  public static void printInfo1(Vehicle c){
    System.out.println("The Model is : "+c.ModelName());
    System.out.println("The Year: "+c.VehicleYear());
  }

}

