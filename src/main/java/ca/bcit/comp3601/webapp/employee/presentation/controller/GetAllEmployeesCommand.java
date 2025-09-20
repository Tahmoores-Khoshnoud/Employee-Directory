package ca.bcit.comp3601.webapp.employee.presentation.controller;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GetAllEmployeesCommand extends AbstractCommand
{
	Logger logger = LogManager.getLogger( GetAllEmployeesCommand.class );

	@Override
	public void execute( HttpServletRequest request )
	{
		
		try
		{
			request.getSession().setAttribute( "employees", employeeServices.getEmployeeList() );
		} 
		catch ( SQLException | ClassNotFoundException e)
		{
			logger.error("Couldn't get list of employees", e) ;
		}
		
	}
}
