package ca.bcit.comp3601.webapp.employee.presentation.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import ca.bcit.comp3601.webapp.employee.data.Database;

public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = -5525587496043178670L;

	private static final String COMMANDS_FILE = "/WEB-INF/classes/commands.properties";

	// Initial command
	private static final String SERVICE_INIT_ACTION = "service.getEmployees";

	private Logger logger = LogManager.getLogger(EmployeeServlet.class);
	private static Properties commandsProps;

	@Override
	public void init(ServletConfig config) throws ServletException {

		new Database().init(config.getInitParameter("driver"), 
							config.getInitParameter("url"),
							config.getInitParameter("user"), 
							config.getInitParameter("password"));
		logger.info("Database is connected!");

		commandsProps = new Properties();
		try {
			commandsProps.load(new FileInputStream(config.getServletContext().getRealPath(COMMANDS_FILE)));
			logger.info("Command properties loaded!");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			logger.fatal("Can't find " + COMMANDS_FILE, e);
		} catch (IOException e) {
			e.printStackTrace();
			logger.fatal("Problem loading " + COMMANDS_FILE, e);
		} catch (Exception e) {
			e.printStackTrace();
			logger.fatal("something went wrong " + e);
		}
	};


	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter( "action" );
		Command c;
		try {
			c = getCommand( action );
			c.execute( (HttpServletRequest) request);
		} 
		catch (Exception e) 
		{
			logger.fatal( "something went wrong in doFilter " + e );
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/JSPs/index.jsp");
		dispatcher.forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
	
	@Override
	public void destroy() {
		// TODO close DB connections etc.

	}

	private Command getCommand(String action) throws Exception {

		/* First time in, call initialisation command */
		if (action == null) {
			action = SERVICE_INIT_ACTION;
		}

		/* Simple factory for the commands */
		String clazz = commandsProps.getProperty(action);
		Command command = (Command) Class.forName(clazz).getDeclaredConstructor().newInstance();

		return command;
	}
}
