let farmerCount = 1;


document.getElementById("loginTab").addEventListener("click", () => {
    document.getElementById("loginForm").classList.remove("hidden");
    document.getElementById("signupForm").classList.add("hidden");
    document.getElementById("loginTab").classList.add("active-tab");
    document.getElementById("signupTab").classList.remove("active-tab");


    clearMessages();
});

document.getElementById("signupTab").addEventListener("click", () => {
    document.getElementById("signupForm").classList.remove("hidden");
    document.getElementById("loginForm").classList.add("hidden");
    document.getElementById("signupTab").classList.add("active-tab");
    document.getElementById("loginTab").classList.remove("active-tab");


    clearMessages();
});


function addFarmerName() {
    if (farmerCount >= 100) {
        alert("You can only add up to 100 farmers.");
        return;
    }
    farmerCount++;
    const container = document.getElementById("farmerNamesContainer");
    const input = document.createElement("input");
    input.type = "text";
    input.name = "farmerName";
    input.placeholder = "Farmer Name";
    input.required = true;
    container.appendChild(input);
}


function clearMessages() {
    document.getElementById("loginMessage").innerText = "";
    document.getElementById("signupMessage").innerText = "";
}


document.getElementById("signupForm").addEventListener("submit", function (e) {
    e.preventDefault();

    clearMessages();

    const groupData = {
        groupName: document.getElementById("groupName").value.trim(),
        product: document.getElementById("product").value.trim(),
        email: document.getElementById("email").value.trim(),
        phone: document.getElementById("phone").value.trim(),
        location: document.getElementById("location").value.trim(),
        password: document.getElementById("password").value,
        farmers: []
    };

    const farmerInputs = document.querySelectorAll('[name="farmerName"]');
    farmerInputs.forEach(input => {
        const name = input.value.trim();
        if (name) groupData.farmers.push({ name });
    });

    fetch("/api/groups", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(groupData)
    })
        .then(response => {
            if (!response.ok) return response.json().then(err => Promise.reject(err));
            return response.json();
        })
        .then(data => {
            document.getElementById("signupMessage").innerText = `Group "${data.groupName}" registered successfully! Redirecting to login...`;
            document.getElementById("signupMessage").style.color = "green";


            document.getElementById("signupForm").reset();
            document.getElementById("farmerNamesContainer").innerHTML = '';
            addFarmerName();
            farmerCount = 1;


            setTimeout(() => {
                document.getElementById("signupForm").classList.add("hidden");
                document.getElementById("loginForm").classList.remove("hidden");

                document.getElementById("signupTab").classList.remove("active-tab");
                document.getElementById("loginTab").classList.add("active-tab");

                document.getElementById("signupMessage").innerText = "";
            }, 2000);
        })
        .catch(err => {
            let msg = "Registration failed.";
            if (err && err.message) msg += " " + err.message;
            document.getElementById("signupMessage").innerText = msg;
            document.getElementById("signupMessage").style.color = "red";
        });
});


document.getElementById("loginForm").addEventListener("submit", function (e) {
    e.preventDefault();

    clearMessages();

    const loginData = {
        groupName: document.getElementById("loginGroup").value.trim(),
        password: document.getElementById("loginPassword").value
    };

    fetch("/api/groups/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(loginData)
    })
        .then(response => {
            if (!response.ok) return response.json().then(err => Promise.reject(err));
            return response.json();
        })
        .then(data => {

            sessionStorage.setItem("token", data.token);

            window.location.href = "dashboard.html";
        })
        .catch(err => {
            let msg = "Login failed. Check group name or password.";
            if (err && err.message) msg += " " + err.message;
            document.getElementById("loginMessage").innerText = msg;
            document.getElementById("loginMessage").style.color = "red";
        });
});


window.addEventListener("DOMContentLoaded", () => {
    if (sessionStorage.getItem("token")) {
        window.location.href = "dashboard.html";
        return;
    }

    document.getElementById("loginForm").classList.remove("hidden");
    document.getElementById("signupForm").classList.add("hidden");
    document.getElementById("loginTab").classList.add("active-tab");
    document.getElementById("signupTab").classList.remove("active-tab");

    clearMessages();
});




