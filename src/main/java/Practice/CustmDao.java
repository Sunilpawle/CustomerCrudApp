package Practice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class CustmDao {
	Connection con ;
	PreparedStatement ps;
	ResultSet  rs ;
	String query ;
    public CustmDao() {}
	public int insertCustomer(Customer cust ) {
		int rows =0 ;
		query = "insert into Customer values(?,?,?,?,?)";
		try {
			con = MyDBConfig.getConnection();
			ps = con.prepareStatement(query);
			ps.setInt(1, cust.getId());
			ps.setString(2,cust.getName());
			ps.setInt(3,cust.getAge());
			ps.setString(4,cust.getEmail());
			ps.setDouble(5,cust.getBalance());
			rows = ps.executeUpdate(); 
			} catch (Exception e) {
			
			e.printStackTrace();
		   }
		return rows;
		}
    public void ReadAllCustomer() {
    	int rows =0 ;
    	String query ="Select * from customer";
    	con = MyDBConfig.getConnection();
    	try {
			ps = con.prepareStatement(query);
			rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(
					"Id: " + rs.getInt("id")+ 
					" Name: "   + rs.getString("name") +
                    " Age: "    + rs.getInt("age") +
                    " Email: "   + rs.getString("Email")+
                    " Balance: " + rs.getDouble("balance")
				);
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
    	}
    public int  UpdateCustomer(Customer cust ) {
    	int rows =0 ;
    	String query = "Update customer set name=?,age=?, Email=?, balance=? where id=? ";
    	try {
    		con = MyDBConfig.getConnection();
			ps =con.prepareStatement(query);
	            ps.setString(1, cust.getName());
	            ps.setInt(2, cust.getAge());
	            ps.setString(3, cust.getEmail());
	            ps.setDouble(4,cust.getBalance());
	            ps.setInt(5, cust.getId());
	            
	            rows = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return rows;
    }
    public int DeleteCustomer(int id ) {
    	int rows =0 ;
    	String query = "delete from customer where id =?";
    	try {
    		con = MyDBConfig.getConnection();
			ps = con.prepareStatement(query);
			 ps.setInt(1, id);
	            rows = ps.executeUpdate();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return rows;
    	}
    }
