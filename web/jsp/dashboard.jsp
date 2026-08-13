<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Dashboard</title>
<link rel="stylesheet" href="css/style.css">

<style>
.dashboard-grid {
    display: flex;
    gap: 20px;
    justify-content: center;
    flex-wrap: wrap;
}

.card {
    width: 260px;
    padding: 20px;
    border-radius: 12px;
    background: white;
    box-shadow: 0px 5px 15px rgba(0,0,0,0.1);
    text-align: center;
}

.card h3 {
    margin-bottom: 10px;
}

.success { color: green; }
.error { color: red; }
</style>

</head>

<body>

<div class="header">TruVerify Dashboard</div>

<div class="container">

<h2>Welcome 👋</h2>
<p>Secure Banking Verification System</p>

<br>

<div class="dashboard-grid">

    <!-- KYC STATUS CARD -->
    <div class="card">

        <h3>KYC Status</h3>

        <%
        String kycStatus = (String) session.getAttribute("kycStatus");

        if ("VERIFIED".equals(kycStatus)) {
        %>
            <p class="success">✔ Verified</p>
        <%
        } else {
        %>
            <p class="error">✖ Not Completed</p>
            <br>
            <a href="kyc" class="btn">Start KYC</a>
        <%
        }
        %>

    </div>

    <!-- SECURITY CARD -->
    <div class="card">
        <h3>Security Level</h3>
        <p>High 🔒</p>
    </div>

    <!-- PROFILE CARD -->
    <div class="card">
        <h3>Profile</h3>
        <p>Active User</p>
    </div>

</div>

</div>

</body>
</html>