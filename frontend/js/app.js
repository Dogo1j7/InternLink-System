const API_URL = "http://localhost:8080/api/auth";

// ---------------- REGISTER ----------------

const registerForm = document.getElementById("registerForm");

if (registerForm) {

    registerForm.addEventListener("submit", async (e) => {

        e.preventDefault();

        const user = {

            fullName: document.getElementById("fullName").value,
            email: document.getElementById("email").value,
            password: document.getElementById("password").value,
            role: document.getElementById("role").value

        };

        try {

            const response = await fetch(API_URL + "/register", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(user)

            });

            if (response.ok) {

                alert("Registration successful!");

                window.location.href = "login.html";

            } else {

                const message = await response.text();

                alert(message);

            }

        } catch (error) {

            console.error(error);

            alert("Cannot connect to backend.");

        }

    });

}


// ---------------- LOGIN ----------------

const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", async (e) => {

        e.preventDefault();

        const loginData = {

            email: document.getElementById("email").value,
            password: document.getElementById("password").value

        };

        try {

            const response = await fetch(API_URL + "/login", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(loginData)

            });

            if (!response.ok) {

                alert("Invalid email or password");

                return;

            }

            const user = await response.json();

            alert(user.message);

            if (user.role === "STUDENT") {

                window.location.href = "student/dashboard.html";

            } else if (user.role === "COMPANY") {

                window.location.href = "company/dashboard.html";

            } else if (user.role === "SUPERVISOR") {

                window.location.href = "supervisor/dashboard.html";

            } else if (user.role === "ADMIN") {

                window.location.href = "admin/dashboard.html";

            }

        } catch (error) {

            console.error(error);

            alert("Cannot connect to backend.");

        }

    });

}

// ================= COMPANY INTERNSHIP =================


const internshipForm = document.getElementById("internshipForm");


if(internshipForm){


    internshipForm.addEventListener("submit", async function(e){

        e.preventDefault();


        const internship = {

            title: document.getElementById("title").value,

            description: document.getElementById("description").value,

            companyName: document.getElementById("companyName").value,

            location: document.getElementById("location").value,

            duration: document.getElementById("duration").value

        };


        try{


            const response = await fetch(
                "http://localhost:8080/api/internships",
                {

                    method:"POST",

                    headers:{
                        "Content-Type":"application/json"
                    },

                    body:JSON.stringify(internship)

                }
            );


            if(response.ok){

                alert("Internship posted successfully");

                internshipForm.reset();

                loadInternships();

            }
            else{

                alert("Failed to post internship");

            }


        }catch(error){

            console.log(error);

            alert("Backend not connected");

        }


    });


}



// GET INTERNSHIPS

async function loadInternships(){


    const list = document.getElementById("internshipList");


    if(!list) return;



    try{


        const response = await fetch(
            "http://localhost:8080/api/internships"
        );


        const data = await response.json();



        list.innerHTML="";



        data.forEach(item=>{


            list.innerHTML += `

            <div>

            <h4>${item.title}</h4>

            <p>${item.description}</p>

            <p>${item.companyName}</p>

            <p>${item.location}</p>

            <p>${item.duration}</p>

            </div>

            <hr>

            `;


        });


    }catch(error){

        console.log(error);

    }


}



loadInternships();

// ================= STUDENT VIEW INTERNSHIPS =================


async function loadStudentInternships(){


    const list = document.getElementById("internshipList");


    if(!list) return;



    const response = await fetch(
        "http://localhost:8080/api/internships"
    );


    const internships = await response.json();



    list.innerHTML = "";



    internships.forEach(item => {


        list.innerHTML += `

        <div class="card">

        <h3>${item.title}</h3>

        <p>${item.description}</p>

        <p>${item.companyName}</p>

        <p>${item.location}</p>

        <p>${item.duration}</p>


        <button onclick="applyInternship(${item.id})">
        Apply
        </button>


        </div>

        <hr>

        `;


    });


}



async function applyInternship(id){


    const application = {


        studentName:"Juma Massoud",

        studentEmail:"juma@gmail.com",

        internshipId:id


    };



    const response = await fetch(
        "http://localhost:8080/api/applications",
        {

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify(application)

        }
    );



    if(response.ok){

        alert("Application submitted successfully");

    }

    else{

        alert("Application failed");

    }


}



loadStudentInternships();

// ================= COMPANY VIEW APPLICATIONS =================


async function loadApplications(){


    const list = document.getElementById("applicationList");


    if(!list) return;



    const response = await fetch(
        "http://localhost:8080/api/applications"
    );


    const applications = await response.json();



    list.innerHTML="";



    applications.forEach(app => {


        list.innerHTML += `

        <div class="card">

        <h4>${app.studentName}</h4>

        <p>Email: ${app.studentEmail}</p>

        <p>Internship ID: ${app.internshipId}</p>

        <p>Status: ${app.status}</p>


        <button onclick="updateApplication(${app.id},'ACCEPTED')">
        Accept
        </button>


        <button onclick="updateApplication(${app.id},'REJECTED')">
        Reject
        </button>


        </div>

        <hr>

        `;


    });


}



async function updateApplication(id,status){


    const response = await fetch(

        `http://localhost:8080/api/applications/${id}?status=${status}`,

        {

        method:"PUT"

        }

    );


    if(response.ok){

        alert("Application updated");

        loadApplications();

    }


}



loadApplications();

async function loadMyApplications(){


    const box = document.getElementById("myApplications");


    if(!box) return;



    const response = await fetch(
        "http://localhost:8080/api/applications/student/juma@gmail.com"
    );


    const applications = await response.json();



    box.innerHTML = "";



    applications.forEach(app => {


        box.innerHTML += `

        <div class="card">

            <p>
            Internship ID: ${app.internshipId}
            </p>

            <p>
            Status:
            <strong>${app.status}</strong>
            </p>


        </div>

        <hr>

        `;


    });


}



loadMyApplications();

async function loadMyApplications(){


    const box = document.getElementById("myApplications");


    if(!box) return;


    const response = await fetch(
        "http://localhost:8080/api/applications/student/juma@gmail.com"
    );


    const applications = await response.json();


    box.innerHTML="";


    applications.forEach(app=>{


        box.innerHTML += `

        <div class="card">

        <h4>Internship Application</h4>

        <p>
        Student: ${app.studentName}
        </p>

        <p>
        Email: ${app.studentEmail}
        </p>

        <p>
        Internship ID: ${app.internshipId}
        </p>

        <p>
        Status:
        <b>${app.status}</b>
        </p>


        </div>

        <hr>

        `;


    });


}


loadMyApplications();