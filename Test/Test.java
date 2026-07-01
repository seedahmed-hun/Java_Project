 import java.util.Scanner;

public class Test {
    public static void main(final String [] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter your name:");
            final String name = scanner.nextLine();
            System.out.printf("hello %s",name);
            System.out.printf("\nWhat is your age %s: ",name);
            final int age = scanner.nextInt();
            System.out.printf("%s you have %d year old",name,age);

            scanner.close();
    }
}

