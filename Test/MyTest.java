package mySystem.Test;

import java.util.Scanner;


public class MyTest {

  public static void main(String[] args) {
  
  Scanner scanner = new Scanner(System.in);
  myRunnabl myrun = new myRunnabl();
  Thread thread = new Thread(myrun);
  
  thread.setDaemon(true);
  thread.start();
  System.out.println("Inter your name before 3 second 🛑");
  
  String name = scanner.nextLine();
  System.out.printf("Hello %s",name);
  
  
  
  
  scanner.close();
  }

}
