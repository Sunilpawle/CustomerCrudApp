package Practice;
import java.util.Scanner;
public class Controller {
    Service service ;
    Scanner scanner = new Scanner(System.in);
    public Controller() {
    	service = new Service();
    }
	public String insertCustomer(Customer cust) {
		boolean  isInserted = service.insertCustomer(cust);
		return isInserted?"Customer Added Sucssefully!": "Insertion Failed";
		}
    public void ReadCustomer() {
    	System.out.println("\n====== All Customers========= ");
		service.ReadCustomer();
		}
    public void UpdateCustomer() {
    	System.out.println("Enter ID to update: ");
        int id = scanner.nextInt();

        System.out.println("Enter New Name: ");
        String name = scanner.next();

        System.out.println("Enter New Age: ");
       int age = scanner.nextInt();

        System.out.println("Enter New Email: ");
       String Email = scanner.next();

        System.out.println("Enter New Balance: ");
        double balance = scanner.nextDouble();
        
        Customer cust = new Customer();
        cust.setId(id);
        cust.setName(name);
        cust.setAge(age);
        cust.setEmail(Email);
        cust.setBalance(balance);
        boolean updated = service.UpdateCustomer(cust);
        System.out.println(updated ? "Update Successful!" : "Update Failed");
	}
    public void deleteCustomer() {
    	System.out.println("Enter Id for Delete: ");
    	 int id = scanner.nextInt();
    	 boolean deleted = service.deleteCustomer(id);
         System.out.println(deleted ? "Delete Successful!" : "Delete Failed");
    }
    
	public void getRegisterPage() {
		System.out.println("\n===== Register Employee =====");
		System.out.println("Enter id: ");
        int id = scanner.nextInt();
        System.out.println("Enter Name: ");
        String name = scanner.next();
        System.out.println("Enter Age: ");
        int age = scanner.nextInt();
        System.out.println("Enter Email: ");
        String Email = scanner.next();
        System.out.println("Enter Balance: ");
        double balance = scanner.nextDouble();
		 
        Customer cust = new Customer();
        cust.setId(id);
        cust.setName(name);
        cust.setAge(age);
        cust.setEmail(Email);
        cust.setBalance(balance);
        
        System.out.println(insertCustomer(cust));
        
	}

}
