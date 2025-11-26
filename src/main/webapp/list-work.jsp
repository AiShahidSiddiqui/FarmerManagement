<%@ page import="java.util.*, dao.FarmerWorkDAOImpl, model.FarmerWork" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Works</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #ff758c, #ff7eb3);
            padding: 40px;
            color: #fff;
        }

        .container {
            max-width: 800px;
            margin: auto;
            background: white;
            color: #333;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.3);
        }

        h1 {
            text-align: center;
            color: #ff4b6e;
        }

        a.add-btn {
            display: inline-block;
            padding: 10px 15px;
            background: #ff4b6e;
            color: white;
            text-decoration: none;
            border-radius: 6px;
            margin-bottom: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        table th {
            background: #ff4b6e;
            color: white;
            padding: 12px;
        }

        table td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
        }

        .edit {
            color: #0072ff;
            font-weight: bold;
        }

        .delete {
            color: #ff0000;
            font-weight: bold;
        }
    </style>
</head>

<body>
<div class="container">
    <h1>All Works</h1>

    <a class="add-btn" href="add-work.jsp">+ Add New Work</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Date</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <%
            List<FarmerWork> list = new FarmerWorkDAOImpl().getAllWork();  // FIXED
            for (FarmerWork w : list) {
        %>
        <tr>
            <td><%= w.getId() %></td>
            <td><%= w.getTitle() %></td>
            <td><%= w.getDate() %></td>
            <td><%= w.getStatus() %></td>
            <td>
                <a class="edit" href="editWork?id=<%= w.getId() %>">Edit</a> |
                <a class="delete" href="deleteWork?id=<%= w.getId() %>"
                   onclick="return confirm('Delete this work?')">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>

</div>
</body>
</html>
