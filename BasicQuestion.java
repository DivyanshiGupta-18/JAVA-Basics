package JavaBasic;

import java.util.Scanner;

public class BasicQuestion {

    public static boolean isPrime(int num){
        if (num <= 1){
            return false;
        }
        for (int i = 2; i < Math.sqrt(num); i++) {
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        //Reverse a String
        
        /*System.out.print("Write your String name: ");
        String name = "car";
        String reversedStr = " "  ;       
        for (int i = 0; i < name.length(); i++) {
            reversedStr = name.charAt(i) + reversedStr;
        }
        System.out.println(reversedStr +" is the reverse of " + name);*/




    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter a number to check : ");
    int number = scanner.nextInt();

    if(isPrime(number)){
        System.out.println(number + " is a prime number.");
    }else{
        System.out.println(number + " is not a prime number.");
    }
    scanner.close();
    }
    
}
