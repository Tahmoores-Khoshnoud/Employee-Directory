package ca.bcit.comp3601.webapp.employee.presentation.controller;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ca.bcit.comp3601.webapp.employee.domain.ApplicationException;
import ca.bcit.comp3601.webapp.employee.domain.Employee;
import ca.bcit.comp3601.webapp.employee.domain.ResponseCode;
import ca.bcit.comp3601.webapp.employee.util.PropertiesUtil;

public class AddEmployeesCommand extends AbstractCommand {

	Logger logger = LogManager.getLogger( AddEmployeesCommand.class );
	
	@Override
	public void execute(HttpServletRequest request)
	{
		ResponseCode responseCode = new ResponseCode();
		String id = request.getParameter("id");
		try
		{
			if (employeeServices.findEmployeeById(id)!=null ) {
				throw new ApplicationException("Duplciated ID" +  id);
			}
			else {
				Employee employee = new Employee();
				employee.setId( request.getParameter("id") );
				employee.setFirstName( request.getParameter( "fname" ) );
				employee.setLastName( request.getParameter( "lname" ) );
				try
				{
					employee.setDob( getDob( request.getParameter("dob")));
				}
				catch ( ParseException pe )
				{
					responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.invalidDate.code" ) );
					responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.invalidDate.desc" ) );
					List<ResponseCode> responses = new ArrayList<ResponseCode>();
					responses.add( responseCode );
					request.setAttribute( "addResponseCode", responses );
					return;
				}
				if (employeeServices.addEmployee( employee )) {
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "add.employee.success.code" ) );
				Object[] args = { employee.getFirstName(), employee.getLastName() };
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "add.employee.success.desc", args ) );
				//refresh the list
				request.getSession().setAttribute( "employees", employeeServices.getEmployeeList() );
				}
				else {
					throw new ApplicationException("Invalid ID " + id);
				}
			}
		} 
		catch ( ApplicationException e ) {
			if (e.getMessage()!=null && e.getMessage().startsWith("Invalid")) {
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.invalid.code" ) );
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.invalid.desc" ) );
				logger.error( "Employee ID" + id + " Already exists and didn't get added!" );
			}else {
				responseCode.setCode( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.duplicate.code" ) );
				responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.add.employee.duplicate.desc" ) );
				logger.error( "Employee ID" + id + " Already exists and didn't get added!" );
			}
			
		}
		catch ( ClassNotFoundException e )
		{
			logger.error( "Could NOT add Employee ID: " + id , e );
			responseCode.setCode(  PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.generic.code" ) );
			responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.generic.desc") );
		} 
		catch ( SQLException e )
		{	
			logger.error( "Could NOT add Employee ID: " + id , e );
			responseCode.setCode(  PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.generic.code" ) );
			responseCode.setDesc( PropertiesUtil.getString( EMPLOYEE_RESOURCE_BUNDLE, "error.generic.desc") );
		}
		finally
		{
			request.setAttribute( "addResponseCode", responseCode );
		}
	}

	private Date getDob(String dob) throws ParseException
	{
		DateFormat format = new SimpleDateFormat( "yyyy/MM/dd" );
		return format.parse(dob);
	}
	
}
