<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
	<title>Register</title>
	<link rel="stylesheet" href="css/style.css">
	
<style>

.form-group {
    margin-bottom: 15px;
    text-align: left;
}

input, select {
    width: 100%;
    padding: 12px;
    border-radius: 5px;
    border: 1px solid #ccc;
}

label {
    font-weight: bold;
    display: block;
    margin-bottom: 5px;
}

</style>

<script>
function calculateAge() {
    let dob = document.getElementById("dob").value;
    let today = new Date();
    let birthDate = new Date(dob);

    let age = today.getFullYear() - birthDate.getFullYear();
    let m = today.getMonth() - birthDate.getMonth();

    if (m < 0 || (m === 0 && today.getDate() < birthDate.getDate())) {
        age--;
    }

    document.getElementById("age").value = age;

    if (age < 18) {
        alert("Age must be 18+");
    }
}

function validateForm() {

    let password = document.getElementById("password").value;
    let confirmPassword = document.getElementById("confirmPassword").value;

    let passwordRegex = /^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=]).{8,}$/;

    if (!passwordRegex.test(password)) {
        alert("Password must contain 8 chars, 1 uppercase, 1 number, 1 special char");
        return false;
    }

    if (password !== confirmPassword) {
        alert("Passwords do not match");
        return false;
    }

    return true;
}
</script>

</head>

<body>

<div class="header">User Registration</div>

<div class="container">

<h2>Create Account</h2>

<form action="saveUser.action" method="post" onsubmit="return validateForm()">

<!-- Pass bank data explicitly -->
<s:hidden name="customerId" value="%{#session.customerId}"/>
<s:hidden name="name" value="%{#session.name}"/>
<s:hidden name="email" value="%{#session.email}"/>
<s:hidden name="mobile" value="%{#session.mobile}"/>

<div class="form-group">
<label>Full Name</label>
<input type="text" name="name" value="${sessionScope.name}" readonly/>
</div>

<div class="form-group">
<label>Date of Birth</label>
<input type="date" id="dob" name="dob" onchange="calculateAge()"/>
</div>

<div class="form-group">
<label>Age</label>
<input type="text" id="age" name="age" readonly/>
</div>

<div class="form-group">
<label>Gender</label>
<select name="gender">
<option>Male</option>
<option>Female</option>
<option>Other</option>
</select>
</div>

<div class="form-group">
<label>Address</label>
<input type="text" name="address"/>
</div>

<div class="form-group">
<label>City</label>
<input type="text" name="city"/>
</div>

<div class="form-group">
<label>State</label>
<input type="text" name="state"/>
</div>

<div class="form-group">
<label>Pincode</label>
<input type="text" name="pincode"/>
</div>

<div class="form-group">
<label>Mobile</label>
<input type="text" value="${sessionScope.mobile}" readonly/>
</div>

<div class="form-group">
<label>Email</label>
<input type="text" value="${sessionScope.email}" readonly/>
</div>

<div class="form-group">
<label>Username</label>
<input type="text" name="username"/>
</div>

<div class="form-group">
<label>Password</label>
<input type="password" id="password" name="password"/>
</div>

<div class="form-group">
<label>Confirm Password</label>
<input type="password" id="confirmPassword"/>
</div>

<div class="form-group">
<label>Account Type</label>
<select name="accountType">
<option>Savings</option>
<option>Current</option>
</select>
</div>

<br>

<input type="submit" value="Register" class="btn"/>

</form>

</div>

</body>
</html>