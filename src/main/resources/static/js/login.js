

document.addEventListener("DOMContentLoaded", () => {

	



document.getElementById("submitbtn").addEventListener("click",async (event)=>
{
	
	event.preventDefault();
	let username=document.getElementById("username").value.trim();
	let password=document.getElementById("password").value.trim();
	let msg=document.getElementById("msg");
	msg.innerHTML = "";
	 msg.className = "message";
	if(username=="" || password=="")
	{
		msg.innerHTML="All fields are required";
		msg.classList.add("error");	
		return;
	}
	
	let userObj={"username":username,"password":password}
	let response=await fetch("/api/auth/login",{
		method:"POST",
		headers: {
		                "Content-Type": "application/json"
		          },
		body: JSON.stringify(userObj)
	});
	let data=await response.json();
	
	
	if(data.status === "SUCCESS")
	{
		msg.innerHTML="Login successful";
		msg.classList.add("success");
		document.getElementById("username").value="";
		document.getElementById("password").value="";
		
		if (data.role === "USER") {
			localStorage.setItem("loggedInUser", username);
		     window.location.href = "ledger.html";
		 }
		 else if (data.role === "ADMIN") {
		     window.location.href = "admin.html";
		 }

	}
	else {
		msg.innerHTML = "Invalid username or password";
		   msg.className = "message error";

		}
	
})

})