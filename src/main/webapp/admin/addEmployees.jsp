<div class="segment">
	<div class="head">
		<h2>Add Employees</h2>
	</div>
	<div>
		<form method="POST" accept-charset="utf-8">            
		    <div  class="field">
		    	<label for="idLbl">ID:</label>
		    	<div class="input">
		    		<input type="text" name="id" value="" id="id" title="ID"/>
		    	</div>
		    </div>
		    <div  class="field">
		    	<label for="fnLbl">First Name:</label>
		    	<div class="input">
		    		<input type="text" name="fname" value="" id="fname" title="First Name"/>
		    	</div>
		    </div>
		    <div  class="field">
		    	<label for="lnLbl">Last Name:</label>
		    	<div class="input">
		    		<input type="text" name="lname" value="" id="lname" title="Last Name"/>
		    	</div>
		    </div>
		   <div  class="field">
		    	<label for="lnLbl" >DOB:</label>
		    	<div class="input">
		    		<input type="text" name="dob" value="" id="dob" title="Date of Birth" placeholder="YYYY/MM/DD"/>
		    	</div>
		    </div>
			<div  class="submit">
				 <input type="hidden" name="action" value="service.addEmployees" />
			    <input type="submit" name="submit" value="Add Employees" id="submit"/>
			</div>
		</form>
		
		<!--  if you're on EL 3.0 (Java EE 7 or higher ; WildFly, Tomcat 8, GlassFish 4, etc), 
											then you can use the new += operator for this: -->
		${addResponseCode ne null? 'Response Code:  '+= addResponseCode.code : ""}
		${addResponseCode ne null? 'Description:  '+= addResponseCode.desc : ""}
		
	
	</div>
</div>