
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Sign Up</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">

<style>
* {
    box-sizing: border-box;
    margin: 0;
    padding: 0;
}

body {
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 25px;
    font-family: 'Poppins', sans-serif;
    background: linear-gradient(135deg, #71b7e6, #9b59b6);
}

.signup-container {
    width: 100%;
    max-width: 480px;
    padding: 40px;
    background: rgba(255, 255, 255, 0.95);
    border-radius: 20px;
    box-shadow: 0 15px 35px rgba(0, 0, 0, 0.15);
    backdrop-filter: blur(10px);
    border: 1px solid rgba(255,255,255,0.4);
    position: relative;
    overflow: hidden;
    animation: fadeIn 0.6s ease;
}

.signup-container::before {
    content: "";
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 6px;
    background: linear-gradient(90deg, #71b7e6, #9b59b6);
}

h1 {
    text-align: center;
    font-size: 30px;
    font-weight: 700;
    margin-bottom: 8px;
    background: linear-gradient(135deg, #587fe5, #9b59b6);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
}

.subtitle {
    text-align: center;
    color: #777;
    font-size: 13px;
    margin-bottom: 30px;
}

.input-group {
    position: relative;
    margin-bottom: 24px;
}

.input-group input {
    width: 100%;
    padding: 13px 5px;
    border: none;
    border-bottom: 2px solid #ddd;
    outline: none;
    background: transparent;
    font-family: inherit;
    font-size: 14px;
    transition: 0.3s;
}

.input-group input:focus {
    border-bottom-color: #9b59b6;
}

.input-group label {
    position: absolute;
    left: 5px;
    top: 13px;
    color: #888;
    font-size: 14px;
    pointer-events: none;
    transition: 0.3s;
}

.input-group input:focus ~ label,
.input-group input:valid ~ label {
    top: -10px;
    font-size: 11px;
    color: #8e44ad;
}

.signup-btn {
    width: 100%;
    padding: 14px;
    border: none;
    border-radius: 30px;
    background: linear-gradient(135deg, #587fe5, #9b59b6);
    color: white;
    font-family: inherit;
    font-size: 15px;
    font-weight: 600;
    cursor: pointer;
    transition: 0.3s;
    margin-top: 5px;
}

.signup-btn:hover {
    transform: translateY(-3px);
    box-shadow: 0 8px 20px rgba(142, 68, 173, 0.3);
}

.login-link {
    text-align: center;
    margin-top: 22px;
    font-size: 13px;
    color: #777;
}

.login-link a {
    color: #8e44ad;
    font-weight: 600;
    text-decoration: none;
}

.login-link a:hover {
    text-decoration: underline;
}

.error-message {
    color: #d63031;
    background: #ffeaea;
    padding: 10px;
    border-radius: 8px;
    font-size: 12px;
    margin-bottom: 18px;
    text-align: center;
}

@keyframes fadeIn {
    from {
        opacity: 0;
        transform: translateY(15px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

@media (max-width: 500px) {
    .signup-container {
        padding: 30px 22px;
    }
}
</style>
</head>

<body>

<div class="signup-container">

    <h1>Create Account</h1>
    <p class="subtitle">Join us and create your account</p>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <div class="error-message">
            <%= request.getAttribute("errorMessage") %>
        </div>
    <% } %>

    <form action="AccountController" method="post">

        <div class="input-group">
            <input type="text" name="username" required autocomplete="username">
            <label>Username</label>
        </div>

        <div class="input-group">
            <input type="email" name="email" required autocomplete="email">
            <label>Email Address</label>
        </div>

        <div class="input-group">
            <input type="password" id="password" name="password" required autocomplete="new-password">
            <label>Password</label>
        </div>

        <div class="input-group">
            <input type="password" id="confirmPassword" name="confirmPassword" required autocomplete="new-password">
            <label>Confirm Password</label>
        </div>

        <p id="passwordError" style="color: red; font-size: 12px; margin-top: -15px; margin-bottom: 15px; display: none;">
            Passwords don't match!
        </p>
		<input hidden="true" type="text" name="action" value="signUp">
        <button type="submit" class="signup-btn">Sign Up</button>

    </form>

    <p class="login-link">
        Already have an account?
        <a href="login.jsp">Login</a>
    </p>

</div>

<script>
    document.querySelector("form").addEventListener("submit", function(event) {

        let password = document.getElementById("password").value;
        let confirmPassword = document.getElementById("confirmPassword").value;
        let errorMessage = document.getElementById("passwordError");

        if (password !== confirmPassword) {

            event.preventDefault();

            errorMessage.style.display = "block";

        } else {

            errorMessage.style.display = "none";

        }

    });
</script>

</body>
</html>
