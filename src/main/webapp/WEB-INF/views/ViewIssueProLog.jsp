<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.snehal.processedMaterial.*" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>View Issued Raw Materials</title>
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
    <h1>View Issued Raw Materials</h1>
    <%
        List<IssueProcessed> issuedProList = (List<IssueProcessed>) request.getAttribute("prolist");
    %>
    <table>
        <thead>
            <tr>
                <th>Issue Raw ID</th>
                <th>Issuer Name</th>
                <th>Processed ID</th>
                <th>Processed Name</th>
                <th>Quantity</th>
                <th>Unit</th>
                <th>Issue Date</th>
                <th>Issue Time</th>
            </tr>
        </thead>
        <tbody>
            <% 
                if (issuedProList != null && !issuedProList.isEmpty()) {
                    for (IssueProcessed i : issuedProList) {
            %>
                <tr>
                    <td><%= i.getIssueProcessedId() %></td>
                    <td><%= i.getIssuername() %></td>
                    <td><%= i.getProcessedId() %></td>
                    <td><%= i.getProcessedName() %></td>
                    <td><%= String.format("%.2f", i.getQuantity()) %></td>
                    <td><%= i.getUnit() %></td>
                    <td><%= i.getIssueDate() %></td>
                    <td><%= i.getIssueTime() %></td>
                </tr>
            <% 
                    }
                } else {
            %>
                <tr>
                    <td colspan="8">No data available</td>
                </tr>
            <% 
                }
            %>
        </tbody>
    </table>
    <a href="welcome">Go to Home Page</a>
</body>
</html>
