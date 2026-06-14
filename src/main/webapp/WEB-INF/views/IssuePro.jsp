<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Issue Processed Material</title>
    <style>
        @keyframes fadeIn {
            from {
                opacity: 0;
            }
            to {
                opacity: 1;
            }
        }

        @keyframes gradient {
            0% {
                background-position: 0% 50%;
            }
            50% {
                background-position: 100% 50%;
            }
            100% {
                background-position: 0% 50%;
            }
        }

        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background: linear-gradient(45deg, #5F9EA0, #d3d3d3);
            background-size: 400% 400%;
            animation: gradient 15s ease infinite;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            padding: 0;
            color: #333;
        }

        form {
            background-color: #fff;
            padding: 20px;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
            max-width: 500px;
            width: 100%;
            border-radius: 8px;
            animation: fadeIn 2s;
        }

        h1 {
            text-align: center;
            color: #5F9EA0;
        }

        label {
            display: block;
            margin: 10px 0 5px;
            font-weight: bold;
            color: #555;
        }

        input, select {
            width: 100%;
            padding: 8px;
            margin: 5px 0 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        input:focus, select:focus {
            border-color: #5F9EA0;
            outline: none;
            box-shadow: 0 0 5px rgba(95, 158, 160, 0.5);
        }

        button {
            background-color: #5F9EA0;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #4e7a7a;
        }
    </style>
</head>
<body>
    <h1>Issue Processed Material</h1>
    <form action="IssuedPro" method="post">
        <label for="issueProcessedId">Processed ID</label>
        <input type="text" id="issueProcessedId" name="processedId" value="<%= request.getParameter("proId") %>" readonly>

        <label for="processedName">Processed Name</label>
        <input type="text" id="processedName" name="processedName" value="<%= request.getParameter("proName") %>" readonly>

        <label for="quantity">Quantity</label>
        <input type="number" id="quantity" name="quantity" required>

        <label for="unit">Unit</label>
        <select id="unit" name="unit" required>
            <option value="pcs">Pcs</option>
            <option value="litre">Litre</option>
            <option value="kg">Kg</option>
        </select>

        <label for="issuerName">Issuer Name</label>
        <input type="text" id="issuerName" name="issuername" required>

        <label for="issueDate">Issue Date</label>
        <input type="text" id="issueDate" name="issueDate" value="<%= new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()) %>" required>

        <label for="issueTime">Issue Time</label>
        <input type="text" id="issueTime" name="issueTime" value="<%= new java.text.SimpleDateFormat("HH:mm").format(new java.util.Date()) %>" required>

        <button type="submit">Issue</button>
    </form>
</body>
</html>
