
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Error</title>

<style>
    * {
        box-sizing: border-box;
        margin: 0;
        padding: 0;
        font-family: 'Poppins', sans-serif;
    }

    body {
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(135deg, #71b7e6, #9b59b6);
        padding: 20px;
    }

    .container {
        width: 100%;
        max-width: 500px;
        background: rgba(255, 255, 255, 0.95);
        padding: 40px;
        border-radius: 20px;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
        text-align: center;
        position: relative;
        overflow: hidden;
    }

    .container::before {
        content: "";
        position: absolute;
        top: 0;
        left: 0;
        width: 100%;
        height: 7px;
        background: linear-gradient(135deg, #71b7e6, #9b59b6);
    }

    h1 {
        color: #9b59b6;
        margin-bottom: 20px;
        font-size: 32px;
    }

    p {
        color: #555;
        font-size: 16px;
        margin-bottom: 25px;
    }

    .error-message {
        background: #fff0f0;
        color: #c0392b;
        padding: 15px;
        border-radius: 10px;
        margin-bottom: 25px;
        overflow-wrap: anywhere;
    }

    a {
        display: inline-block;
        text-decoration: none;
        color: white;
        background: linear-gradient(135deg, #71b7e6, #9b59b6);
        padding: 12px 25px;
        border-radius: 8px;
        font-weight: bold;
    }
</style>
</head>

<body>

    <div class="container">
        <h1>Something Went Wrong!</h1>

        <p>Sorry, we couldn't complete your request.</p>

        <div class="error-message">
            <%= request.getAttribute("errorMessage") != null
                ? request.getAttribute("errorMessage")
                : "An unexpected error occurred. Please try again later." %>
        </div>

        <a href="ItemController?action=showItems">Back to Items</a>
    </div>

</body>
</html>
