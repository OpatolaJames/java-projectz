simport java.util.Scanner;
public class BudgetCLI {
public static int[] amount = {0, 0, 0, 0};
public  static void expenses(Scanner scanner){

String[] categories = {"Food", "Transport", "Internet", "rent/utilities"};

for (int i = 0; i < categories.length; i++){
System.out.println((i + 1) + ". " + categories[i] );
}
System.out.print("Enter a number: ");
int userChoice = scanner.nextInt();

scanner.nextLine();
int CategoryIndex = userChoice -1 ;
System.out.print("Enter the amount spent on " + categories[CategoryIndex] + ": ");
amount[CategoryIndex] = scanner.nextInt(); 
}

public static void main (String a[]){
Scanner scanner = new Scanner(System.in);
int  choice = 0;
while (choice !=5){
System.out.println("1.	Enter expenses");
 System.out.println("2.    View expenses");
 System.out.println("3.    Check budget");
System.out.println("4.    Category summary");
 System.out.println("5.    quit");
System.out.println();
System.out.print("Enter a number: ");

choice = scanner.nextInt();
scanner.nextLine();
switch (choice){
case 1 :
expenses(scanner);

	 System.out.println("Expenses entered successfully");
break;
case 2 :
	 System.out.println(java.util.Arrays.toString(amount));
break;
case 3 :
	 System.out.println("Budget printed!");
break;
case 4 :
 	System.out.println("Categories displayed!");
break;
case 5 :
	 System.out.println("Terminating application...");
break;
default:
	System.out.println("Enter a valid number!");
}
}
}
}
