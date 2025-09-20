<div class="segment">
	<div class="head">
		<h2>Remove an Employee</h2>
	</div>
	<div>
		<form method="POST" accept-charset="utf-8">            
		    <div  class="field">
		    	<label for="idLbl">ID:</label>
		    	<div class="input">
		    		<input type="text" name="id" value="" id="id" title="ID"/>
		    	</div>
		    </div>
		    
			<div  class="submit">
				 <input type="hidden" name="action" value="service.deleteEmployees" />
			    <input type="submit" name="submit" value="Delete" id="submit"/>
			</div>
		</form>
		
		<!--  if you're on EL 3.0 (Java EE 7 or higher ; WildFly, Tomcat 8, GlassFish 4, etc), 
											then you can use the new += operator for this: -->
		${delResponseCode ne null? 'Response Code:  '+= delResponseCode.code : ""}
		${delResponseCode ne null? 'Description:  '+= delResponseCode.desc : ""}
		
	</div>
</div>