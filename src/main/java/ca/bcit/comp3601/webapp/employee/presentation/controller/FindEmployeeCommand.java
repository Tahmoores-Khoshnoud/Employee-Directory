package ca.bcit.comp3601.webapp.employee.presentation.controller;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ca.bcit.comp3601.webapp.employee.domain.Employee;
import ca.bcit.comp3601.webapp.employee.domain.ResponseCode;
import ca.bcit.comp3601.webapp.employee.util.PropertiesUtil;

public class FindEmployeeCommand extends AbstractCommand 
{
	Logger logger = LogManager.getLogger( FindEmployeeCommand.class );
	
	@Override
	public void execute(HttpServletRequest request)
	{
		ResponseCode responseCode = new ResponseCode();
		String empId = request.getParameter( "id" );
		Employee employee = null;
		
		try
		{
			employee = employeeServices.findEmployeeById( empId );
		}
		catch ( SQLException | ClassNotFoundException e )
		{
			logger.error( "Could NOT find Employee : " + employee , e );
		} 
		
		finally
		{
			if ( employee!=null )
			{
				request.setAttribute( "foundEmp", employee )  ;
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "find.employee.success.code" ) );
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "find.employee.success.desc" ) );
			}
			else
			{
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.find.employee.code" ) );
				Object[] args = { empId };
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.find.employee.desc", args ) );	
			}
			request.setAttribute( "findResponseCode", responseCode );
		}
	}

}
