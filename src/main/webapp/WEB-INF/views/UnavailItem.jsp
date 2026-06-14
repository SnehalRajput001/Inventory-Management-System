<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.snehal.processedMaterial.*" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>View Unavailable Processed Materials</title>
    <style>
        @keyframes fadeIn {
            from {
                opacity: 0;
            }
            to {
                opacity: 1;
            }
        }

        @keyframes gradientBackground {
            0% { background-position: 0% 0%; }
            50% { background-position: 100% 100%; }
            100% { background-position: 0% 0%; }
        }

        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background: linear-gradient(45deg, #5F9EA0, #e0f2f1);
            background-size: 400% 400%;
            animation: gradientBackground 15s ease infinite;
        }

        h1 {
            text-align: center;
            color: #5F9EA0;
            margin-bottom: 20px;
            animation: fadeIn 2s;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
            background-color: #fff;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            animation: fadeIn 2s;
        }

        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }

        th {
            background-color: #b0e0e6; /* Light Cadet Blue */
            font-weight: bold;
        }

        tr:hover {
            background-color: #e0ffff; /* Pale Turquoise */
        }

        a {
            text-decoration: none;
            color: #5F9EA0;
            font-weight: bold;
            display: inline-block;
            margin-top: 20px;
            transition: color 0.3s ease, text-decoration 0.3s ease;
        }

        a:hover {
            color: #00796b;
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h1>View Unavailable Processed Materials</h1>
    <%
    List<ProcessedMaterial> processedmaterial = (List<ProcessedMaterial>) request.getAttribute("prolist");
    %>
    <table>
        <thead>
            <tr>
                <th>Id</th>
                <th>Name</th>
                <th>Quantity</th>
                <th>Unit</th>
                <th>Cost per Unit</th>
                <th>Issue Processed</th>
            </tr>
        </thead>
        <tbody>
            <% 
            if (processedmaterial != null && !processedmaterial.isEmpty()) {
                for (ProcessedMaterial c : processedmaterial) {
                    if (c.getQuantity() <= 0) {
            %>
                <tr>
                    <td><%= c.getProId() %></td>
                    <td><%= c.getName() %></td>
                    <td><%= c.getQuantity() %></td>
                    <td><%= c.getUnit() %></td>
                    <td><%= c.getCostPerUnit() %></td>
                    <td><a href="IssuePro?proId=<%=c.getProId()%>&proName=<%=c.getName()%>">Issue</a></td>
                </tr>
            <% 
                    }
                }
            } else {
            %>
                <tr>
                    <td colspan="6">No data available</td>
                </tr>
            <% 
            }
            %>
        </tbody>
    </table>
    <a href="welcome">Go to Home Page</a>
</body>
</html>
