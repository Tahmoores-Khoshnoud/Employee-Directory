package ca.bcit.comp3601.webapp.employee.data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ca.bcit.comp3601.webapp.employee.domain.Employee;

public class EmployeeDaoImpl implements EmployeeDao
{
	
	private static Logger logger = LogManager.getLogger( EmployeeDaoImpl.class );

	@Override
	public List<Employee> getEmployeeList() throws ClassNotFoundException,SQLException
	{
		List<Employee> employees = new ArrayList<Employee>();
		Statement statement = Database.getConnection().createStatement();
		ResultSet resultSet = statement.executeQuery( SELECT_ALL_EMPLOYEES );
		while ( resultSet.next() )
		{
			Employee emp = new Employee();
			emp.setId( resultSet.getString("ID") );
			emp.setFirstName( resultSet.getString("firstName"));
			emp.setLastName( resultSet.getString("lastName"));
			emp.setDob( resultSet.getDate("dob"));
			employees.add(emp);
		}
		return employees;
	}


	@Override
	public boolean addEmployee( Employee employee ) throws ClassNotFoundException, SQLException
	{
		boolean result = false;
		PreparedStatement ps = Database.getConnection().prepareStatement(ADD_EMPLOYEE);
		ps.setString( 1, employee.getId());
		ps.setString( 2, employee.getFirstName() );
		ps.setString( 3, employee.getLastName() );
		ps.setDate( 4, new java.sql.Date (employee.getDob().getTime() ) );
		if ( ps.executeUpdate() == 1 )
		{
			result = true;
		}
		
		logger.info( employee.toString() + String.format("\"%s\"", result? "Added Successfully" : " NOT Added!") );
		return true;
	}

	@Override
	public boolean removeEmployee( Employee employee )throws ClassNotFoundException, SQLException
	{
		boolean result = false;
		PreparedStatement ps = Database.getConnection().prepareStatement(REMOVE_EMPLOYEE);
		ps.setString(1, employee.getId() );
		
		if ( ps.executeUpdate()==1 )
		{
			result =true;
		}
			
		logger.info( employee.toString() + String.format("\"%s\"", result? "Removed Successfully" : " NOT Removed!") );
		return result;
	}

	@Override
	public Employee findEmployeeById(String id) throws ClassNotFoundException, SQLException
	{
		PreparedStatement ps = Database.getConnection().prepareStatement( FIND_EMPLYEE_BY_ID );
		ps.setString(1, id );
		ResultSet resultSet = ps.executeQuery();
		Employee emp = new Employee();
		while (resultSet.next() )
		{
			emp.setId( resultSet.getString( "ID" ) );
			emp.setFirstName( resultSet.getString( "firstName" ) );
			emp.setLastName( resultSet.getString( "lastName" ) );
			emp.setDob( resultSet.getDate( "dob" ) );
			logger.info(String.format("Found \"%s\"", emp ) );
			return emp;
		}
		
		logger.info( String.format("Didn't find employee by ID of \"%s\"", id ) );
		return null;
	}

}
