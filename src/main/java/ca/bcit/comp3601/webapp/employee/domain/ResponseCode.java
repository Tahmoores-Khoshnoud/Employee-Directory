package ca.bcit.comp3601.webapp.employee.domain;

import java.io.Serializable;

public class ResponseCode implements Serializable
{
	private static final long serialVersionUID = -7067841974862069169L;
	protected String code;
	protected String desc;

	public String getCode()
	{
		return code;
	}

	public void setCode( String value )
	{
		this.code = value;
	}

	public String getDesc()
	{
		return desc;
	}

	public void setDesc( String value )
	{
		this.desc = value;
	}

}
