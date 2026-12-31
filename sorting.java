import java.util.Scanner;

public class sorting {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numbers[] = new int[8];
        int temp;
        
        System.out.println("Enter 8 numbers : ");
        
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }
        
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
        
        System.out.println("Numbers in Ascending Order:");
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        
        sc.close();
   }
}

