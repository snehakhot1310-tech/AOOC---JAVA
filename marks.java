public class marks {
   public static void main(String[] args) {
        int subject1 = 87;
        int subject2 = 92;
        int subject3 = 84;
        int subject4 = 90;
        
        int total;
        double percentage;
        
        total = subject1 + subject2 + subject3 + subject4;
        percentage = total / 4.0;
        
        System.out.println("Marks of first subject : " + subject1);
        System.out.println("Marks of second subject : " + subject2);
        System.out.println("Marks of third subject : " + subject3);
        System.out.println("Marks of fourth subject : " + subject4);
        
        System.out.println("total marks :- " + total);
        System.out.println("Percentage :- " + percentage);
        
        if (percentage > 75) {
            System.out.println("Result = Excellent");
            }
        else if (percentage > 60) {
            System.out.println("Result = First Class");
            }
        else if (percentage > 50) {
            System.out.println("Result = Second Class");
            }
        else if (percentage > 35) {
            System.out.println("Result = Third Class");
            }
        else {
            System.out.println("Result = Fail");
            }
          }
      }

/* Explanation(Logic)
||public class marks {
   public : accessible from outside the class [ function].
   marks : name of the class.
||public static void main(String[] args) {
   static (keyword): to call the function without creating and object.
   void : this means that the funtion does not return any value.
   string[] : used to store an array of strings.
   args : Variable name used to receive command-line arguments.
||int subject1 = 87;
  int subject2 = 92;
  int subject3 = 84;
  int subject4 = 90;
   int : Data type used to store whole numbers.
   subject1: Variable name.
   = : Assignment operator.
   
 ||System.out.println("Marks of first subject : " + subject1);
   System.out.println("Marks of second subject : " + subject2);
   System.out.println("Marks of third subject : " + subject3);
   System.out.println("Marks of fourth subject : " + subject4);
   : Displaying students marks.
   System – A predefined class in Java.
   out – A standard output stream.
   println() – A function used to print information and move to the next line.
   The + operator joins the text with the variable value.
||System.out.println("total marks :- " + total);
||System.out.println("Percentage :- " + percentage);
: Displaying Total and Percentage
if-else-if ladder: 
An if-else-if ladder is a decision-making statement in Java.
It is used when we have multiple conditions and want to execute the block whose condition is true.*/


   

   
   
   
   




















































