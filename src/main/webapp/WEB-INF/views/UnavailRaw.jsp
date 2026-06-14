<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.snehal.rawMaterial.*" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Unavailable Raw Materials</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f4f4f4;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
            background-color: #fff;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #f2f2f2;
            font-weight: bold;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        a {
            text-decoration: none;
            color: #4CAF50;
            font-weight: bold;
            display: inline-block;
            margin-top: 20px;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h1>Unavailable Raw Materials</h1>
    <%
    List<RawMaterial> rawmaterial = (List<RawMaterial>) request.getAttribute("rawlist");
    %>
    <table>
        <thead>
            <tr>
                <th>Id</th>
                <th>Name</th>
                <th>Quantity</th>
                <th>Unit</th>
                <th>Cost per Unit</th>
            </tr>
        </thead>
        <tbody>
            <% 
            if (rawmaterial != null) {
                boolean hasData = false;
                for (RawMaterial c : rawmaterial) {
                    // Check if the quantity is zero or less
                    if (c.getQuantity() <= 0) {
                        hasData = true;
            %>
                <tr>
                    <td><%= c.getRawId() %></td>
                    <td><%= c.getName() %></td>
                    <td><%= String.format("%.2f", c.getQuantity()) %></td>
                    <td><%= c.getUnit() %></td>
                    <td><%= c.getCostPerUnit() %></td>
                </tr>
            <% 
                    }
                }
                if (!hasData) {
            %>
                <tr>
                    <td colspan="5">No unavailable raw materials</td>
                </tr>
            <% 
                }
            } else {
            %>
                <tr>
                    <td colspan="5">No data available</td>
                </tr>
            <% 
            }
            %>
        </tbody>
    </table>
    <a href="welcome">Go to Home Page</a>
</body>
</html>
