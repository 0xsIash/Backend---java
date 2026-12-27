
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            outline: none;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }

        body {
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            padding: 25px;
            background: linear-gradient(135deg, #71b7e6, #9b59b6);
        }

        /* Main Container */

        .container {
            max-width: 480px;
            width: 100%;
            background: rgba(255, 255, 255, 0.95);
            padding: 45px 50px;
            border-radius: 20px;
            box-shadow: 0 15px 50px rgba(0, 0, 0, 0.2);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.3);
            position: relative;
            overflow: hidden;
            animation: fadeInUp 0.6s ease-out;
        }

        .container::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 5px;
            background: linear-gradient(90deg, #71b7e6, #9b59b6);
        }

        /* Heading */

        .text {
            font-size: 2.8rem;
            font-weight: 700;
            text-align: center;
            background: linear-gradient(45deg, #71b7e6, #9b59b6);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            margin-bottom: 15px;
            letter-spacing: 1px;
        }

        .subtitle {
            text-align: center;
            color: #777;
            font-size: 0.95rem;
            margin-bottom: 45px;
        }

        /* Form */

        form {
            width: 100%;
        }

        .form-row {
            margin-bottom: 35px;
        }

        .input-data {
            width: 100%;
            height: 70px;
            position: relative;
        }

        .input-data input {
            display: block;
            width: 100%;
            height: 100%;
            border: none;
            font-size: 1.05rem;
            background: transparent;
            padding-top: 15px;
            color: #333;
            border-bottom: 2px solid rgba(0, 0, 0, 0.12);
            transition: all 0.3s ease;
        }

        .input-data input:focus ~ label,
        .input-data input:valid ~ label {
            transform: translateY(-35px);
            font-size: 0.95rem;
            color: #3498db;
        }

        .input-data label {
            position: absolute;
            bottom: 25px;
            left: 0;
            color: #666;
            font-size: 1.1rem;
            pointer-events: none;
            transition: all 0.3s ease;
            font-weight: 500;
        }

        .underline {
            position: absolute;
            bottom: 0;
            height: 2px;
            width: 100%;
            background: rgba(0, 0, 0, 0.12);
        }

        .underline::before {
            position: absolute;
            content: "";
            height: 100%;
            width: 100%;
            background: linear-gradient(90deg, #71b7e6, #9b59b6);
            transform: scaleX(0);
            transform-origin: center;
            transition: transform 0.3s ease;
        }

        .input-data input:focus ~ .underline::before,
        .input-data input:valid ~ .underline::before {
            transform: scaleX(1);
        }

        .input-data input:focus {
            border-bottom: 2px solid transparent;
        }

        /* Error Message */

        .error-message {
            background: #fff0f0;
            color: #c0392b;
            padding: 13px 15px;
            border-radius: 10px;
            margin-bottom: 25px;
            font-size: 0.9rem;
            text-align: center;
            overflow-wrap: anywhere;
            border-left: 4px solid #e74c3c;
        }

        /* Login Button */

        .button {
            display: block;
            width: 100%;
            padding: 17px 30px;
            margin: 45px auto 10px;
            font-size: 1.1rem;
            font-weight: 600;
            letter-spacing: 1px;
            text-transform: uppercase;
            border: none;
            border-radius: 50px;
            cursor: pointer;
            background: linear-gradient(45deg, #71b7e6, #9b59b6);
            color: white;
            transition: all 0.4s ease;
            box-shadow: 0 10px 30px rgba(113, 183, 230, 0.4);
        }

        .button:hover {
            transform: translateY(-3px);
            box-shadow: 0 15px 40px rgba(113, 183, 230, 0.6);
        }

        .button:active {
            transform: translateY(-1px);
        }

        /* Remember Me Custom Checkbox */

        .remember-me {
            margin-top: 15px;
            margin-bottom: 5px;
            padding-left: 5px;
        }

        .custom-checkbox {
            display: inline-flex;
            align-items: center;
            gap: 10px;
            cursor: pointer;
            user-select: none;
        }

        .custom-checkbox input {
            position: absolute;
            opacity: 0;
            width: 1px;
            height: 1px;
        }

        .checkmark {
            width: 20px;
            height: 20px;
            min-width: 20px;
            border: 2px solid #a8a8b5;
            border-radius: 6px;
            background: white;
            display: flex;
            align-items: center;
            justify-content: center;
            transition: all 0.3s ease;
        }

        .custom-checkbox input:checked + .checkmark {
            background: linear-gradient(135deg, #71b7e6, #9b59b6);
            border-color: transparent;
            box-shadow: 0 3px 10px rgba(155, 89, 182, 0.25);
        }

        .checkmark::after {
            content: "";
            width: 5px;
            height: 9px;
            border: solid white;
            border-width: 0 2px 2px 0;
            transform: rotate(45deg) scale(0);
            transition: transform 0.2s ease;
            margin-top: -2px;
        }

        .custom-checkbox input:checked + .checkmark::after {
            transform: rotate(45deg) scale(1);
        }

        .remember-text {
            color: #666;
            font-size: 0.95rem;
            font-weight: 500;
            transition: color 0.3s ease;
        }

        .custom-checkbox:hover .remember-text {
            color: #8e44ad;
        }

        .custom-checkbox:hover .checkmark {
            border-color: #9b59b6;
        }

        .custom-checkbox input:focus-visible + .checkmark {
            outline: 3px solid rgba(113, 183, 230, 0.4);
            outline-offset: 3px;
        }

        /* Sign Up Link */

        .signup-link {
            text-align: center;
            margin-top: 22px;
            font-size: 13px;
            color: #777;
        }

        .signup-link a {
            color: #8e44ad;
            font-weight: 600;
            text-decoration: none;
        }

        .signup-link a:hover {
            text-decoration: underline;
        }

        /* Animation */

        @keyframes fadeInUp {
            from {
                opacity: 0;
                transform: translateY(20px);
            }

            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        /* Responsive Design */

        @media (max-width: 480px) {

            .container {
                padding: 35px 25px;
            }

            .text {
                font-size: 2.3rem;
            }

            .button {
                padding: 15px 20px;
                font-size: 1rem;
            }
        }

    </style>
</head>

<body>

    <div class="container">

        <div class="text">
            Welcome Back
        </div>

        <p class="subtitle">
            Login to access your Items Management
        </p>

        <% if (request.getAttribute("errorMessage") != null) { %>

            <div class="error-message">
                <%= request.getAttribute("errorMessage") %>
            </div>

        <% } %>

        <form action="${pageContext.request.contextPath}/AccountController" method="post">

            <!-- Username or Email -->

            <div class="form-row">

                <div class="input-data">

                    <input type="text"
                           name="usernameOrEmail"
                           autocomplete="username"
                           required>

                    <div class="underline"></div>

                    <label>Username/Email</label>

                </div>

            </div>

            <!-- Password -->

            <div class="form-row">

                <div class="input-data">

                    <input type="password"
                           name="password"
                           autocomplete="current-password"
                           required>

                    <div class="underline"></div>

                    <label>Password</label>

                </div>

            </div>

            <input type="hidden" name="action" value="login">
            
            <!-- Remember Me -->

            <div class="remember-me">

                <label class="custom-checkbox">

                    <input type="checkbox"
                           name="rememberMe"
                           value="true">

                    <span class="checkmark"></span>

                    <span class="remember-text">
                        Remember Me
                    </span>

                </label>

            </div>

            <!-- Login Button -->

            <input type="submit" value="Login" class="button">

        </form>

        <!-- Sign Up -->

        <p class="signup-link">

            Don't have an account?

            <a href="${pageContext.request.contextPath}/AccountController?action=signUp">
                Sign Up
            </a>

        </p>

    </div>

</body>
</html>
