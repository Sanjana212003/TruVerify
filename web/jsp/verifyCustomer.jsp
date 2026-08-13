<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Customer Verification</title>
	<link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="header">Customer Verification</div>
<div class="container">

    <h2>Verify Your Details</h2>

    <s:form action="verifyCustomer">
        <s:textfield name="customerId" label="Customer ID"/>
        <s:textfield name="emailOrMobile" label="Email or Mobile"/>

        <s:submit value="Verify" cssClass="btn"/>
    </s:form>

    <s:fielderror/>
    <s:actionerror/>

</div>
</body>
</html>