package Practice;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Controller cl  = new Controller();
		Scanner scanner = new Scanner(System.in);
		while(true) {
			System.out.println("\n 1>Insert  2>ReadAllCust  3>Update  4>delete  5>Exit");
			System.out.println("Enter the Choice: ");
			int choice = scanner.nextInt();
			
			switch(choice) {
			case 1: cl.getRegisterPage(); break;
			case 2: cl.ReadCustomer(); break;
			case 3: cl.UpdateCustomer(); break;
			case 4: cl.deleteCustomer(); break;
			case 5: System.out.println("Bye!");
            return;
            default : System.out.println("Invalid choice Entered");
			}
		}
		
		
		
	}

}
