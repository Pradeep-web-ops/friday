let formData = document.querySelector('form');
formData.addEventListener('submit',(a)=>{
        a.preventDefault();

    let user=document.getElementById('user').value;
    let pass=document.getElementById('pass').value;
    let cpass=document.getElementById('cpass').value;
    let mail=document.getElementById('mail').value;
    let num=document.getElementById('num').value;
    // let gen=document.getElementById('gender').value;
    let gen = document.querySelector('input[name="gender"]:checked');
    let date=document.getElementById('date').value;

    let uerror=document.getElementById('uerror');
    let perror=document.getElementById('perror');
    let cperror=document.getElementById('cperror');
    let merror=document.getElementById('merror');
    let nerror=document.getElementById('nerror');
    let gerror=document.getElementById('gerror');
    let derror=document.getElementById('derror');


    uerror.textContent="";
    perror.textContent="";
    cperror.textContent="";
    merror.textContent="";
    nerror.textContent="";
    gerror.textContent="";
    derror.textContent="";

    ////USERNAME
    let valid=true;
    let userValue=user.trim()//remove the space when the user enter along with space
    if(!userValue)
    {
        uerror.textContent="username cannot be empty";
        valid=false;
    }
    else if(userValue.length<2 || userValue.length>15)
    {
        uerror.textContent="character should between 2 to 15";
        valid=false;
    }
    else if(!/^[A-Za-z0-9]+$/.test(userValue))
    {
        uerror.textContent="should uppercase, lowercase and numbers"
        valid=false;
    }

    ///////PASSWORD
    let passValue=pass.trim();
    if(!passValue)
    {
        perror.textContent="password cannont be empty"
        valid=false;
    }
    else if(passValue.length<2 || passValue.length>15)
    {
        perror.textContent="password should between 2 to 15 character";
        valid=false;
    }
    else if(!/[A-Z]/.test(passValue) || !/[a-z]/.test(passValue) || !/[0-9]/.test(passValue))
    {
        perror.textContent = "uppercase, lowercase, numbers are required"
        valid=false;
    }
    
    ////CONFIRM PASSWORD
    let cpassValue=cpass.trim();
    if(!cpassValue)
    {
        cperror.textContent="confirm password can not be empty";
        valid=false;
    }
    else if(cpassValue!==passValue)
    {
        cperror.textContent="password should match";
        valid=false;
    }


    ////MAIL VALIDATION
    let mailValue=mail.trim();
    if(!mailValue)
    {
        merror.textContent="mail can not be empty";
        valid=false;
    }
    else if(!/[^\s@]+@[^\s@]+\.[^\s@]+$/.test(mailValue))
    {
        merror.textContent="enter valid mail id";
        valid=false;
    }

    ////NUMBER VALIDATION
    let numValue=num.trim()
    if(!numValue)
    {
        nerror.textContent="number can not be empty";
    }
    else if(!/^[0-9]+$/.test(numValue))
    {
        nerror.textContent="only numbers are allowed";
        valid=false;
    }
    else if(!/^[6-9]\d[0-9]+$/.test(numValue))
    {
        nerror.textContent="enter valid number"
        valid=false;
    }
    else if(numValue.length!==10)
    {
        nerror.textContent="enter 10 digit number";
        valid=false;
    }


    ////DOB VALIDATION
    let dateValue=date.trim();
    if(!dateValue)
    {
        derror.textContent="date can not be empty"
    }
    else
    {
        let dobValue=new Date(dateValue);
        let currentDate=new Date();
        if(isNaN(dobValue.getTime()))
        {
            derror.textContent="enter valid date format";
            valid=false;
        }
        else if(dobValue >= currentDate)
        {
            derror.textContent="enter valid date of birth";
            valid=false;
        }
    }

    //GENDER VALIDATION
    let genValue = gen ? gen.value : "";
    if(!genValue)
    {
        gerror.textContent="can not be empty";
        valid=false;
    }


    //// FORM VALIDATION
    if(valid)
    {
        let signupData={
            username:userValue,
            password:passValue,
            confirmpassword:cpassValue,
            Email:mailValue,
            number:numValue,
            DOB:dateValue,
            Gender:genValue
        }

        localStorage.setItem('signupData', JSON.stringify(signupData));
        alert("signup successfull");
        formData.reset();
        window.location.href="../HTML/login.html"
    }
})