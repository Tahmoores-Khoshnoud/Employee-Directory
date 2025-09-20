package ca.bcit.comp3601.webapp.employee.service;

import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;

import ca.bcit.comp3601.webapp.employee.data.EmployeeDao;
import ca.bcit.comp3601.webapp.employee.data.EmployeeDaoImpl;
import ca.bcit.comp3601.webapp.employee.domain.Employee;

public class EmployeeServicesImpl implements EmployeeServices
{
	private EmployeeDao empDao;
	
	public  EmployeeServicesImpl()
	{
		empDao = new EmployeeDaoImpl();
	}
	
	
	@Override
	public List<Employee> getEmployeeList() throws ClassNotFoundException, SQLException
	{
		return empDao.getEmployeeList();
	}

	@Override
	public Employee findEmployeeById( String id ) throws ClassNotFoundException, SQLException
	{
		return empDao.findEmployeeById(id);
	}

	@Override
	public boolean addEmployee( Employee employee ) throws ClassNotFoundException, SQLException
	{
		
		if ( isValidEmployeeID(employee) )
		{
			return empDao.addEmployee(employee);
		}
		return false;
	}

	@Override
	public boolean removeEmployee( Employee employee ) throws ClassNotFoundException, SQLException
	{
		if ( isValidEmployeeID(employee) )
		{
			return empDao.removeEmployee( employee );
		}
		return false;
	}

	private boolean isValidEmployeeID( Employee employee )
	{
		return Pattern.matches( EMP_ID_PATTERN, employee.getId() );
	}
}
