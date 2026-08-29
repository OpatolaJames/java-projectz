import java.util.Scanner;
public class Hello {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // System.out.print("num1: ");
        // int num1 = scanner.nextInt();
        // System.out.print("num2: ");
        // int num2 = scanner.nextInt();
        // boolean result = num1 <= num2  ;
        // System.out.println();
        // System.out.println("result:".toUpperCase() + result );
        System.out.println("Enter a number");
        int n = scanner.nextInt();
        String result = n ==1 ? "Monday":n ==2 ? "Tuesday": n ==3 ? "Wednesday" : n ==4 ? "Thursday" : n ==5 ? "Friday" :  n ==6 ? "Saturday" : "Sunday"  ;
                System.out.println("Corresponding day of the week: " + result );
        //     System.out.println("Enter a number");
        //     int n = 2; 
        //    int result = n ==1 ? 7: 8 ;
        //     System.out.println(result);

    }   
        
}