package ca.bcit.comp3601.webapp.employee.data;

import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

import ca.bcit.comp3601.webapp.employee.domain.Employee;
import ca.bcit.comp3601.webapp.employee.util.PropertiesUtil;

public interface EmployeeDao
{
	
	
	static final String DB_BUNDLE_NAME = "db";
	static final ResourceBundle DB_RESOURCE_BUNDLE = ResourceBundle.getBundle( DB_BUNDLE_NAME );
	final static String DRIVER = PropertiesUtil.getString(DB_RESOURCE_BUNDLE, "driver");
	final static String HOST = PropertiesUtil.getString(DB_RESOURCE_BUNDLE, "host");
	final static String USER = PropertiesUtil.getString(DB_RESOURCE_BUNDLE, "user");
	final static String PASSWORD = PropertiesUtil.getString(DB_RESOURCE_BUNDLE, "password");
	final static String DB = PropertiesUtil.getString(DB_RESOURCE_BUNDLE, "database");
	
	final static String SELECT_ALL_EMPLOYEES = "SELECT * from Employees";
	final static String ADD_EMPLOYEE= "INSERT INTO Employees"
			+ "([ID]"
			+ ",[firstName]"
			+ ",[lastName]"
			+ ",[dob])"
		+ "VALUES"
			+ "(?"
			+ ",?"
			+ ",?"
			+ ",?);";

	final static String REMOVE_EMPLOYEE= "DELETE FROM Employees "
			+ "WHERE ID=?";
	
	final static String FIND_EMPLYEE_BY_ID="SELECT * FROM Employees WHERE ID=?";
	
	List<Employee> getEmployeeList() throws ClassNotFoundException, SQLException;
	boolean addEmployee( Employee employee ) throws ClassNotFoundException, SQLException;
	boolean removeEmployee( Employee employee )throws ClassNotFoundException, SQLException;
	Employee findEmployeeById(String id) throws ClassNotFoundException, SQLException;
	
}
