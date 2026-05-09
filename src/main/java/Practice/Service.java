package Practice;

public class Service {
	CustmDao dao ;
	public Service() {
		dao = new CustmDao();
	}
	public boolean insertCustomer(Customer cust) {
		int rows = dao.insertCustomer(cust);
		return rows > 0;
		}
   public void ReadCustomer() {
		dao.ReadAllCustomer();
	 }
   public boolean UpdateCustomer(Customer cust) {
	   int rows = dao.UpdateCustomer(cust);
	   return rows > 0;
   }
   public boolean deleteCustomer(int id) {
	   int rows = dao.DeleteCustomer(id);
	return rows >0;
	   
   }

}
