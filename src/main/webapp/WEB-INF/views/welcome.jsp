<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <style>
        @keyframes fadeIn {
            from {
                opacity: 0;
            }
            to {
                opacity: 1;
            }
        }

        body {
            font-family: Arial, sans-serif;
            margin: 0;
            display: flex;
            min-height: 100vh; /* Ensure body takes full height */
            background-color: #e0f2f1; /* Light Cadet Blue */
            animation: fadeIn 2s;
        }

        .sidebar {
            width: 250px;
            background-color: #5F9EA0; /* Cadet Blue */
            padding: 20px;
            box-shadow: 2px 0 5px rgba(0, 0, 0, 0.1);
            height: 100vh; /* Full height */
            position: fixed;
            top: 0;
            left: 0;
            overflow-y: auto; /* Add vertical scrollbar if needed */
            color: #fff;
            animation: fadeIn 2s;
        }

        .sidebar h2 {
            margin-top: 0;
            font-size: 1.5em;
        }

        .sidebar ul {
            list-style: none;
            padding: 0;
            margin: 0;
        }

        .sidebar ul li {
            margin-bottom: 10px;
        }

        .sidebar ul li a {
            text-decoration: none;
            color: #fff;
            display: block;
            padding: 10px;
            border-radius: 5px;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        .sidebar ul li a:hover {
            background-color: #4a7f7f; /* Slightly darker Cadet Blue */
            transform: scale(1.02); /* Slightly enlarge the link */
        }

        .main-content {
            margin-left: 270px; /* Space for the sidebar */
            padding: 20px;
            flex: 1;
            overflow: auto; /* Ensure content doesn't overflow */
            animation: fadeIn 2s;
        }
    </style>
</head>
<body>
    <div class="sidebar">
        <h2>Dashboard</h2>
        <ul>
            <li><a href="AddMaterial">Add Raw Material</a></li>
            <li><a href="ViewAll">View Raw Materials</a></li>
            <li><a href="DeleteRaw">Delete Raw Material</a></li>
            <li><a href="UpdateRaw">Update Raw Material Quantity</a></li>
            <li><a href="AddItem">Add Processed Item</a></li>
            <li><a href="ViewAllPro">View Processed Items</a></li>
            <li><a href="DeleteItem">Delete Processed Item</a></li>
            <li><a href="UpdateItem">Update Processed Item Quantity</a></li>
            <li><a href="viewIssueRaw">View Issue Raw Material Logs</a></li>
            <li><a href="viewIssuePro">View Issue Processed Item Logs</a></li>
            <li><a href="UnavailRaw">Show Unavailable Raw Materials</a></li>
            <li><a href="UnavailItem">Show Unavailable Processed Items</a></li>
            <li><a href="ChangePass">Change Password</a></li>
        </ul>
    </div>
    <div class="main-content">
        <!-- Your main content goes here -->
    </div>
</body>
</html>
