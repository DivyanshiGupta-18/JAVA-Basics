package JavaBasic;
//Topic-5
public class Arrays4 {
    // Arrays are used to store multiple values in a single variable, instead of declaring separate variables for each value.
    public static void main(String[] args) {
        String[] carts = {"Volvo", "BMW", "Ford", "Mazda"};
System.out.println(carts[2]);


//array loop
String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
for (int i = 0; i < cars.length; i++) {
  System.out.println(cars[i]);
}


//multi-dimensional array
int[][] myNumbers = { {1, 2, 3, 4}, {5, 6, 7} };
for (int i = 0; i < myNumbers.length; ++i) {
  for (int j = 0; j < myNumbers[i].length; ++j) {
    System.out.println(myNumbers[i][j]);
  }
}
    }
}
