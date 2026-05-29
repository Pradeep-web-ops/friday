let loginForm=document.querySelector('form');
loginForm.addEventListener('submit', (e) => {
    e.preventDefault();

    let valid = true;

    let email = document.getElementById('mail').value;
    let pass = document.getElementById('pass').value;

    let merror = document.getElementById('merror');
    let perror = document.getElementById('perror');

    merror.textContent = "";
    perror.textContent = "";

    // EMAIL
    let mailValue = email.trim();

    if (!mailValue) {
        merror.textContent = "mail cannot be empty";
        valid = false;
    } 
    else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(mailValue)) {
        merror.textContent = "enter valid mail id";
        valid = false;
    }

    // PASSWORD
    let passValue = pass.trim();

    if (!passValue) {
        perror.textContent = "password cannot be empty";
        valid = false;
    } 
    else if (passValue.length < 2 || passValue.length > 15) {
        perror.textContent = "password should be 2 to 15 characters";
        valid = false;
    } 
    else if (!/[A-Z]/.test(passValue) || !/[a-z]/.test(passValue) || !/[0-9]/.test(passValue)) {
        perror.textContent = "uppercase, lowercase, number required";
        valid = false;
    }

    if (!valid) return;

    // CHECK LOCAL STORAGE
    let storeData = JSON.parse(localStorage.getItem('signupData'));

    if (!storeData) {
        alert('user not found');
        return;
    }

    if (mailValue !== storeData.Email || passValue !== storeData.password) {
        alert('invalid credentials');
        return;
    } else {
        localStorage.setItem("loggedIn",true)
        alert('Login Successful ✅');
        window.location.href="../HTML/home.html"
    }
});