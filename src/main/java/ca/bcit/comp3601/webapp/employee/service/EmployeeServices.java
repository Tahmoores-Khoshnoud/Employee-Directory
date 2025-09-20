package ca.bcit.comp3601.webapp.employee.service;

import java.sql.SQLException;
import java.util.List;

import ca.bcit.comp3601.webapp.employee.domain.Employee;

public interface EmployeeServices
{
	static final String EMP_ID_PATTERN="[A][0][0-9]{7}";
	
	List<Employee> getEmployeeList() throws ClassNotFoundException, SQLException ;
	Employee findEmployeeById( String id ) throws ClassNotFoundException, SQLException;
	boolean addEmployee( Employee employee ) throws ClassNotFoundException, SQLException;
	boolean removeEmployee( Employee employee ) throws ClassNotFoundException, SQLException;
}
