<div class="segment">
	<div class="head">
		<h2>Find An Employee By ID</h2>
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
				 <input type="hidden" name="action" value="service.findEmployees" />
			    <input type="submit" name="submit" value="Search" id="submit"/>
			</div>
		</form>
		
		${foundEmp eq null ?"":"Found " }
		
		${foundEmp.firstName}
		${foundEmp.lastName}
		
		<br></br>
		
		<!--  In EL 2.2 you can use concat method to concatenate Strings. See deleteEmployees for EL 3.0 style  -->
		${findResponseCode ne null? 'Response Code:  '.concat( findResponseCode.code) : ""}
		${findResponseCode ne null? 'Description:  '.concat( findResponseCode.desc): "" }
	</div>
	
</div>		