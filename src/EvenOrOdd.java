import java.util.Scanner;
public class EvenOrOdd {
    public static void main(String[] args)
    {
        //creates a scanner to take in a provided number by the user
        Scanner userInput = new Scanner(System.in);

        //Asks user for integer input and stores the integer
        System.out.println("Please Enter a Number: ");
        int number = userInput.nextInt();

        //checks if number is odd or even and prints the appropriate response
        if (number % 2 == 0){
            System.out.println(number + " is even");
        } else {
            System.out.println(number + " is odd");
        }

        if (number > 0);

    }
}
