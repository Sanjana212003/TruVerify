<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Login</title>
	<link rel="stylesheet" href="css/style.css">

<style>
.form-group {
    margin-bottom: 15px;
    text-align: left;
}

input {
    width: 100%;
    padding: 12px;
    border-radius: 5px;
    border: 1px solid #ccc;
}
</style>

</head>

<body>

<div class="header">User Login</div>

<div class="container">

<h2>Login</h2>

<s:form action="doLogin">

<table class="form-table">

<tr>
    <td>Username</td>
    <td>
        <input type="text" name="username" class="input-field"/>
    </td>
</tr>

<tr>
    <td>Password</td>
    <td>
        <input type="password" name="password" class="input-field"/>
    </td>
</tr>

<tr>
    <td></td>
    <td>
        <input type="submit" value="Login" class="btn full-btn"/>
    </td>
</tr>

</table>

<s:actionerror/>

</s:form>

</div>

</body>
</html>