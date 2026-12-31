import java.util.Scanner;

public class prime {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int count = 0;
        System.out.println("Enter a number : ");
        number = sc.nextInt();
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        System.out.println("Given number : " + number);
        if (number > 1 && count == 2) {
            System.out.println("It is a Prime Number");
        }
        else {
            System.out.println("It is Not a Prime Number");
        }
      
        sc.close();
   }
}

