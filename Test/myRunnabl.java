package mySystem.Test;


public class myRunnabl implements Runnable {
    @Override
    public void run(){
      for(int i=0;i<=3;i++){
    try{
    Thread.sleep(1000);
    }
    catch(InterruptedException e){
      System.out.println("Thread was interrupted");    
    }
    catch (Exception e){
      System.out.println("Something was Wrong 🛑");
    }
    if(i == 3){
      System.out.println("Time's up!");
      System.exit(0);
    }
  }
    }

}
