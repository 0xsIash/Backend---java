<%@page import="com.model.Item"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Update Item</title>

<link rel="stylesheet"
    href="https://cdnjs.cloudflare.com/ajax/libs/meyer-reset/2.0/reset.min.css">

<style>

/* Base styles */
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
    padding: 40px;
    background: linear-gradient(135deg, #71b7e6, #9b59b6);
}

/* Container */
.container {
    max-width: 700px;
    width: 100%;
    background: rgba(255, 255, 255, 0.95);
    padding: 40px 50px;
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
    font-size: 3rem;
    font-weight: 700;
    text-align: center;
    background: linear-gradient(45deg, #71b7e6, #9b59b6);
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    margin-bottom: 50px;
    letter-spacing: 1px;
    text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1);
}

/* Form */
form {
    width: 100%;
}

.form-row {
    display: flex;
    margin-bottom: 40px;
    flex-wrap: wrap;
    gap: 30px;
}

.form-row .input-data {
    width: 100%;
    height: 70px;
    position: relative;
    flex: 1;
    min-width: 250px;
}

/* Input fields */
.input-data input {
    display: block;
    width: 100%;
    height: 100%;
    border: none;
    font-size: 1.1rem;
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

/* Underline */
.input-data .underline {
    position: absolute;
    bottom: 0;
    height: 2px;
    width: 100%;
    background: rgba(0, 0, 0, 0.12);
}

.input-data .underline:before {
    position: absolute;
    content: "";
    height: 100%;
    width: 100%;
    background: linear-gradient(90deg, #71b7e6, #9b59b6);
    transform: scaleX(0);
    transform-origin: center;
    transition: transform 0.3s ease;
}

.input-data input:focus ~ .underline:before,
.input-data input:valid ~ .underline:before {
    transform: scaleX(1);
}

.input-data input:focus {
    border-bottom: 2px solid transparent;
}

/* Submit button */
.button {
    display: block;
    width: 100%;
    max-width: 300px;
    margin: 60px auto 40px;
    padding: 18px 30px;
    font-size: 1.2rem;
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
    position: relative;
    overflow: hidden;
    z-index: 1;
}

.button::before {
    content: '';
    position: absolute;
    top: 0;
    left: -100%;
    width: 100%;
    height: 100%;
    background: linear-gradient(45deg, #9b59b6, #71b7e6);
    transition: all 0.4s ease;
    z-index: -1;
}

.button:hover::before {
    left: 0;
}

.button:hover {
    transform: translateY(-3px);
    box-shadow: 0 15px 40px rgba(113, 183, 230, 0.6);
}

.button:active {
    transform: translateY(-1px);
}

/* Back link */
.back {
    text-align: center;
    margin-top: 30px;
}

.back a {
    color: #666;
    text-decoration: none;
    font-size: 1.1rem;
    font-weight: 500;
    position: relative;
    padding: 10px 20px;
    transition: all 0.3s ease;
    display: inline-block;
}

.back a::before {
    content: '← ';
    transition: all 0.3s ease;
}

.back a:hover {
    color: #3498db;
    transform: translateX(-5px);
}

.back a:hover::before {
    transform: translateX(-5px);
}

.back a::after {
    content: '';
    position: absolute;
    bottom: 0;
    left: 50%;
    width: 0;
    height: 2px;
    background: linear-gradient(90deg, #71b7e6, #9b59b6);
    transition: all 0.3s ease;
    transform: translateX(-50%);
}

.back a:hover::after {
    width: 100%;
}

/* Error Toast */
.toast {
    position: fixed;
    top: 25px;
    right: 25px;
    min-width: 300px;
    max-width: 90%;
    padding: 18px 22px;
    border-radius: 10px;
    color: white;
    font-size: 15px;
    font-weight: 500;
    display: flex;
    align-items: center;
    gap: 12px;
    box-shadow: 0 8px 25px rgba(0, 0, 0, 0.2);
    z-index: 9999;
    animation: slideIn 0.5s ease forwards;
}

.toast.error {
    background: #e74c3c;
}

.toast-icon {
    font-size: 22px;
    font-weight: bold;
}

.toast.hide {
    animation: slideOut 0.5s ease forwards;
}

@keyframes slideIn {
    from {
        opacity: 0;
        transform: translateX(100%);
    }
    to {
        opacity: 1;
        transform: translateX(0);
    }
}

@keyframes slideOut {
    from {
        opacity: 1;
        transform: translateX(0);
    }
    to {
        opacity: 0;
        transform: translateX(120%);
    }
}

/* Fade animation */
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

/* Form animations */
.form-row .input-data {
    animation: fadeInUp 0.6s ease-out forwards;
    opacity: 0;
}

.form-row .input-data:nth-child(1) {
    animation-delay: 0.1s;
}

.form-row .input-data:nth-child(2) {
    animation-delay: 0.2s;
}

.button {
    animation: fadeInUp 0.6s ease-out 0.4s forwards;
    opacity: 0;
}

.back {
    animation: fadeInUp 0.6s ease-out 0.5s forwards;
    opacity: 0;
}

/* Responsive */
@media (max-width: 700px) {
    .container {
        padding: 30px 25px;
        margin: 20px;
    }

    .text {
        font-size: 2.5rem;
        margin-bottom: 40px;
    }

    .form-row {
        flex-direction: column;
        gap: 20px;
        margin-bottom: 20px;
    }

    .form-row .input-data {
        width: 100%;
        min-width: 100%;
    }

    .button {
        max-width: 100%;
        padding: 16px 25px;
        font-size: 1.1rem;
    }
}

@media (max-width: 480px) {
    body {
        padding: 20px 10px;
    }

    .container {
        padding: 25px 20px;
    }

    .text {
        font-size: 2rem;
        margin-bottom: 30px;
    }

    .input-data {
        height: 60px;
    }

    .input-data input {
        font-size: 1rem;
    }

    .button {
        margin: 40px auto 30px;
        padding: 14px 20px;
        font-size: 1rem;
    }

    .back a {
        font-size: 1rem;
    }

    .toast {
        right: 5%;
        min-width: 90%;
    }
}

</style>
</head>

<body>

<%
    Item item = (Item) request.getAttribute("itemData");
    String errorMessage = (String) request.getAttribute("errorMessage");
%>

<% if (errorMessage != null) { %>

    <div class="toast error" id="toast">
        <span class="toast-icon">&#10006;</span>
        <span><%= errorMessage %></span>
    </div>

<% } %>

<div class="container">

    <div class="text">
        Update Item
    </div>

    <form action="ItemController" method="post">

        <div class="form-row">

            <div class="input-data">
                <input type="text"
                    name="name"
                    required
                    value="<%= item.getName() %>">

                <div class="underline"></div>
                <label>Name</label>
            </div>

            <div class="input-data">
                <input type="number"
                    name="price"
                    step="0.01"
                    min="0"
                    required
                    value="<%= item.getPrice() %>">

                <div class="underline"></div>
                <label>PRICE</label>
            </div>

        </div>

        <div class="form-row">

            <div class="input-data">
                <input type="number"
                    name="totalNumber"
                    min="0"
                    required
                    value="<%= item.getTotalNumber() %>">

                <div class="underline"></div>
                <label>TOTAL_NUMBER</label>
            </div>

        </div>

        <input type="hidden"
            name="id"
            value="<%= item.getId() %>">

        <input type="hidden"
            name="action"
            value="editItem">

        <input type="submit"
            value="Update"
            class="button">

    </form>

    <p class="back">
        <a href="ItemController?action=showItems">
            Back To Items
        </a>
    </p>

</div>

<script>

const toast = document.getElementById("toast");

if (toast) {

    setTimeout(() => {

        toast.classList.add("hide");

        setTimeout(() => {
            toast.remove();
        }, 500);

    }, 3000);

}

</script>

</body>
</html>