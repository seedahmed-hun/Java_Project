package mySystem.Exercise;

//import mySystem.Exercise.Engine;


public abstract class Vehicle{
      
        private String model;
        private int year;
        Engine engine;
      
      public String ModelName(){
        return model;
      }
      public int VehicleYear(){
        return year;
      }
      
      public void getName(String model){
        this.model = model;
      }
      public void getYear(int year){
        this.year = year;
      }
      
      abstract void drive();
      
      public void start(Engine e){
        e.startEngine();
      }
      public void stop(Engine e){
        e.stopEngine();
      }
      
}
