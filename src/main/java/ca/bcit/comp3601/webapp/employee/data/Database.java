package ca.bcit.comp3601.webapp.employee.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

	private static Connection connection;
	private static String driver;
	private static String user;
	private static String password;
	private static String url;
	
	public Database(){}
	
	public void init(String driver, String url, String user, String password) {
		Database.driver 	= driver;
		Database.user 		= user;
		Database.password 	= password;
		Database.url 		= url;
		
		try {
			Class.forName(driver);
			connection = DriverManager.getConnection(url, user, password);
		} catch (ClassNotFoundException cnfe) {
			cnfe.printStackTrace();
		} catch (SQLException sqle) {
			sqle.printStackTrace();
		}
    }
	
	protected static Connection getConnection() throws SQLException, ClassNotFoundException 
	{
		if (connection!=null && !connection.isClosed())
		{
			return connection;
		}
		else
		{
			Class.forName(driver);
			connection = DriverManager.getConnection(url, user, password);
			return connection;
		}
	}
}
