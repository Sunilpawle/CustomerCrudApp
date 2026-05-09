package Practice;

public class Customer {
	int id ;
	String name ;
	int age ;
	String Email;
	double balance;
	public Customer() {
		}
	public Customer(int id, String name, int age, String Email, double balance) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.Email = Email;
		this.balance = balance;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		this.Email = email;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", age=" + age + ", email=" + Email + ", balance=" + balance
				+ "]";
	}
	
	
	

}
