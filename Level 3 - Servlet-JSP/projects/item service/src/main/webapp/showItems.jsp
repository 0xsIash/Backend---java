<%@page import="com.model.Item"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Items Management</title>

    <style>

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            min-height: 100vh;
            padding: 24px 40px;
            font-family: Arial, Helvetica, sans-serif;

            background: linear-gradient(
                120deg,
                #587fe5,
                #7650a5
            );

            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            position: relative;

            width: 100%;
            min-height: 610px;
            padding: 35px 45px 45px;

            background: #f7f8fa;
            border-radius: 22px;

            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.12);

            display: flex;
            flex-direction: column;
            align-items: center;
        }

        /* Success Message */

        .toast {
            position: absolute;
            top: 85px;
            left: 50%;
            transform: translateX(-50%);

            padding: 13px 28px;
            min-width: 280px;

            display: flex;
            align-items: center;
            justify-content: center;
            gap: 10px;

            background: linear-gradient(
                110deg,
                #587fe5,
                #7650a5
            );

            color: white;
            font-size: 15px;
            font-weight: bold;

            border-radius: 30px;

            box-shadow: 0 6px 20px rgba(88, 127, 229, 0.25);

            opacity: 1;
            z-index: 1000;

            animation: fadeIn 0.6s ease;
        }

        .toast span {
            font-size: 19px;
            font-weight: bold;
        }

        .toast.hide {
            animation: fadeOut 1.2s ease forwards;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translate(-50%, -15px);
            }

            to {
                opacity: 1;
                transform: translate(-50%, 0);
            }
        }

        @keyframes fadeOut {
            from {
                opacity: 1;
                transform: translate(-50%, 0);
            }

            to {
                opacity: 0;
                transform: translate(-50%, -10px);
            }
        }

        /* Header */

        .top-bar {
            width: 100%;
            display: flex;
            justify-content: flex-end;
            margin-bottom: 15px;
        }

        .logout-btn {
            padding: 12px 25px;
            border: none;
            border-radius: 30px;

            background: linear-gradient(
                110deg,
                #ff6a6a,
                #e53935
            );

            color: white;
            font-size: 14px;
            font-weight: bold;
            cursor: pointer;

            box-shadow: 0 5px 12px rgba(229, 57, 53, 0.25);

            transition: transform 0.2s, box-shadow 0.2s;
        }

        .logout-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(229, 57, 53, 0.4);
        }

        h1 {
            font-size: 48px;
            font-weight: bold;
            margin-bottom: 35px;

            background: linear-gradient(
                90deg,
                #557ce3,
                #7650a5
            );

            background-clip: text;
            -webkit-background-clip: text;
            color: transparent;
        }

        /* Table */

        .table-container {
            width: 100%;
            overflow-x: auto;
            border-radius: 18px;

            box-shadow: 0 12px 25px rgba(0, 0, 0, 0.08);
        }

        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
        }

        thead {
            background: linear-gradient(
                110deg,
                #587fe5,
                #7650a5
            );

            color: white;
        }

        th {
            padding: 24px 18px;
            font-size: 17px;
            font-weight: bold;
            white-space: nowrap;
        }

        td {
            padding: 20px 22px;
            font-size: 16px;
            color: #555;
            white-space: nowrap;
            border-bottom: 1px solid #e5e8ef;
        }

        tbody tr {
            background: #f8f9fc;
            transition: background 0.2s;
        }

        tbody tr:nth-child(even) {
            background: #eef2f9;
        }

        tbody tr:hover {
            background: #e5eaf7;
        }

        td:first-child {
            font-weight: bold;
            color: #333;
        }

        /* Action Buttons */

        .actions {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        button {
            border: none;
            cursor: pointer;
            color: white;
            font-weight: bold;
            font-size: 14px;
            transition: transform 0.2s, box-shadow 0.2s;
        }

        button:hover {
            transform: translateY(-2px);
        }

        .update-btn {
            display: inline-block;
            padding: 12px 22px;

            border: none;
            border-radius: 30px;

            background: linear-gradient(
                120deg,
                #65b85b,
                #48a34b
            );

            color: white;
            font-size: 14px;
            font-weight: bold;
            text-decoration: none;
            cursor: pointer;

            box-shadow: 0 5px 12px rgba(76, 175, 80, 0.25);

            transition: transform 0.2s, box-shadow 0.2s;
        }

        .update-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(76, 175, 80, 0.4);
        }

        .delete-btn {
            display: inline-block;
            padding: 12px 22px;

            border: none;
            border-radius: 30px;

            background: linear-gradient(
                110deg,
                #ff6a00,
                #ff8c00
            );

            color: white;
            font-size: 14px;
            font-weight: bold;
            text-decoration: none;
            cursor: pointer;

            box-shadow: 0 5px 12px rgba(255, 105, 0, 0.25);

            transition: transform 0.2s, box-shadow 0.2s;
        }

        .delete-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(255, 105, 0, 0.4);
        }

        /* Add Button */

        .add-btn {
            display: inline-block;
            margin-top: 45px;
            padding: 20px 45px;

            border: none;
            border-radius: 40px;

            font-size: 19px;
            font-weight: bold;
            letter-spacing: 0.5px;

            background: linear-gradient(
                110deg,
                #587fe5,
                #7650a5
            );

            color: white;
            text-decoration: none;
            cursor: pointer;

            box-shadow: 0 10px 20px rgba(90, 100, 200, 0.25);

            transition: transform 0.2s, box-shadow 0.2s;
        }

        .add-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 12px 25px rgba(90, 100, 200, 0.4);
        }

        /* Empty Message */

        .empty-message {
            text-align: center;
            padding: 35px;
            font-size: 20px;
            font-weight: bold;
            color: #888;
        }

        /* Responsive Design */

        @media (max-width: 768px) {

            body {
                padding: 15px;
            }

            .container {
                padding: 30px 15px;
                min-height: auto;
            }

            h1 {
                font-size: 36px;
            }

            .toast {
                top: 75px;
                min-width: 240px;
                padding: 11px 18px;
                font-size: 13px;
            }

            th, td {
                padding: 15px;
                font-size: 14px;
            }

            .actions {
                gap: 8px;
            }

            .update-btn,
            .delete-btn {
                padding: 10px 14px;
                font-size: 12px;
            }

            .add-btn {
                margin-top: 30px;
                padding: 16px 35px;
            }

            .logout-btn {
                padding: 10px 20px;
            }
        }

    </style>

</head>

<body>

<%
    String successMessage =
        (String) session.getAttribute("successMessage");

    if (successMessage != null) {
        session.removeAttribute("successMessage");
%>

    <div id="toast" class="toast">
        <span>✓</span>
        <%= successMessage %>
    </div>

    <script>

        setTimeout(() => {

            const toast = document.getElementById("toast");

            if (toast) {

                toast.classList.add("hide");

                setTimeout(() => {
                    toast.remove();
                }, 1200);

            }

        }, 500);

    </script>

<%
    }
%>

<%
    List<Item> items =
        (List<Item>) request.getAttribute("allItems");
%>

    <div class="container">

        <!-- Logout Button -->

        <div class="top-bar">

            <form action="AccountController" method="post">

                <input type="hidden" name="action" value="logOut">

                <button type="submit" class="logout-btn">
                    Logout
                </button>

            </form>

        </div>

        <!-- Page Title -->

        <h1>Items</h1>

        <!-- Items Table -->

        <div class="table-container">

            <table>

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>NAME</th>
                        <th>PRICE</th>
                        <th>TOTAL_NUMBER</th>
                        <th>ACTION</th>
                    </tr>

                </thead>

                <tbody>

                <%
                    if (items != null && !items.isEmpty()) {

                        for (Item item : items) {
                %>

                    <tr>

                        <td>
                            <strong><%= item.getId() %></strong>
                        </td>

                        <td>
                            <%= item.getName() %>
                        </td>

                        <td>
                            <%= item.getPrice() %>
                        </td>

                        <td>
                            <%= item.getTotalNumber() %>
                        </td>

                        <td class="actions">

                            <a href="ItemController?action=showItem&id=<%= item.getId() %>"
                               class="update-btn">
                                UPDATE
                            </a>

                            <a href="ItemController?action=deleteItem&id=<%= item.getId() %>"
                               class="delete-btn">
                                DELETE
                            </a>

                        </td>

                    </tr>

                <%
                        }

                    } else {
                %>

                    <tr>

                        <td colspan="5" class="empty-message">
                            No items found
                        </td>

                    </tr>

                <%
                    }
                %>

                </tbody>

            </table>

        </div>

        <!-- Add Item Button -->

        <a href="addItem.jsp" class="add-btn">
            ADD ITEM
        </a>

    </div>

</body>

</html>
