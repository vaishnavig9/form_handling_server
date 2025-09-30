
document.getElementById("userForm").addEventListener("submit",function(event){
    event.preventDefault();//Prevent the default form submission

    const formDate = {
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        contactNumber: document.getElementById("contactNumber").value,
        address: document.getElementById("address").value,
        city: document.getElementById("city").value,
        state: document.getElementById("state").value,
        country: document.getElementById("country").value,
    }

    console.log("Form Data Submitted:",formDate);


    //now call spring boot api and save our data into database

    fetch('http://localhost:8082/api/saveData',
    {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(formDate)
    }).then(response =>{
        if(response.ok){
            document.getElementById("success").innerText="Data saved successfully";
            document.getElementById("userForm").reset(); //Reset the form
        }else{
            alert("Error saving data. Please try again");
        }
    }).catch(error => {
        console.error("Error:", error);
        alert("Error saving data. Please try again.");
    }
    );
});
    
