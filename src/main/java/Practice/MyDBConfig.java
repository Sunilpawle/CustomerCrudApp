package Practice;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyDBConfig {
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/CustomerApp";
			String user ="root";
			String password = "Sunil2304@$";
			con  = DriverManager.getConnection(url, user, password);
			return con;
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return con;
	}

}
