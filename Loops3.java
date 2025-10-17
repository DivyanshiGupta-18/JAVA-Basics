package JavaBasic;

//Loops topic-4
public class Loops3 {

    public static void main(String[] args) {
        //for loop
//When you know exactly how many times you want to loop through a block of code, use the for loop instead of a while loop
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

             //nested loop :- It is also possible to place a loop inside another loop. This is called a nested loop. The "inner loop" will be executed one time for each iteration of the "outer loop":
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }

        //for each loop
        String[] cars = {"Volvo", "BMW", "Ford"};
        for (String i : cars) {
            System.out.println(i);
        }

        //while loop :- The while loop loops through a block of code as long as a specified condition is true:
        int countdown = 3;

        while (countdown > 0) {
            System.out.println(countdown);
            countdown--;
        }

        System.out.println("Happy ever !");

//do-while loop :- The do/while loop is a variant of the while loop. This loop will execute the code block once, before checking if the condition is true. Then it will repeat the loop as long as the condition is true.
        int i = 10;
        do {
            System.out.println("i is " + i);
            i++;
        } while (i < 5);

    }
}



