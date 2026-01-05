document.getElementById("registerbtn").addEventListener("click",async (event)=>
{
	
	event.preventDefault();   
	let msg = document.getElementById("msg");
	let fullname=document.getElementById("fullname").value.trim();
	let username=document.getElementById("username").value.trim();
	let email=document.getElementById("email").value.trim();
	let password=document.getElementById("password").value.trim();
	
	
	msg.innerHTML="";
	msg.className = "message";
	
	if (fullname == "" || username == "" || email == "" || password == "") {
	    msg.innerHTML = "All fields are required";
	    msg.classList.add("error");
	    return;
	}
	let passwordRegex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/;
	let isPasswordValid = passwordRegex.test(password);

	if (isPasswordValid == false) {
	    msg.innerHTML = "Password must be at least 8 characters and contain uppercase, lowercase and number";
	    msg.classList.add("error");
	    return;
	}
	msg.innerHTML = "Registering...";
	msg.classList.add("success");
	
	let user={"fullname":fullname,"username":username,"email":email,"password":password};
	try {
	      
	        let response = await fetch("/api/auth/register", {
	            method: "POST",
	            headers: {
	                "Content-Type": "application/json"
	            },
	            body: JSON.stringify(user)
	        });

	  
	        let data = await response.text();
			
	

		
			if (data === "registeration successfull") {
			    msg.innerHTML = data;
			    msg.className = "message success";

			
			    document.getElementById("fullname").value = "";
			    document.getElementById("username").value = "";
			    document.getElementById("email").value = "";
			    document.getElementById("password").value = "";
			}
	
			else {
			    msg.innerHTML = data;
			    msg.className = "message error";
			}



	    } catch (error) {
	        msg.innerHTML = "Server error. Please try again.";
	        msg.className = "message error";
	    }
})
