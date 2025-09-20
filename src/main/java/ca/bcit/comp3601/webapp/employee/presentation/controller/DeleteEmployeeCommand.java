package ca.bcit.comp3601.webapp.employee.presentation.controller;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ca.bcit.comp3601.webapp.employee.domain.ApplicationException;
import ca.bcit.comp3601.webapp.employee.domain.Employee;
import ca.bcit.comp3601.webapp.employee.domain.ResponseCode;
import ca.bcit.comp3601.webapp.employee.service.EmployeeServices;
import ca.bcit.comp3601.webapp.employee.util.PropertiesUtil;

public class DeleteEmployeeCommand extends AbstractCommand
{
	Logger logger = LogManager.getLogger( DeleteEmployeeCommand.class );
	
	@Override
	public void execute( HttpServletRequest request )
	{
		
		boolean success = false;
		ResponseCode responseCode = new ResponseCode();
		Employee employee=null;
		String id = request.getParameter( "id" );
		try
		{
			employee = employeeServices.findEmployeeById(id);
			if ( employee!=null) {
				success=employeeServices.removeEmployee( employee );
				//refresh the list:
				request.getSession().setAttribute( "employees", employeeServices.getEmployeeList() );
			}
		} 
		catch ( SQLException | ClassNotFoundException  e)
		{
			logger.error( "Could NOT remove Employee : " + employee , e );
		} 
		
		finally
		{
			if ( success )
			{
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "remove.employee.success.code" ) );
				Object[] args ={ employee.getId() };
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "remove.employee.success.desc", args ) );
			}
			else
			{
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.remove.employee.code" ) );
				Object[] args = { id };
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.remove.employee.desc", args ) );
			}
			request.setAttribute( "delResponseCode", responseCode );
		}
	}

}
