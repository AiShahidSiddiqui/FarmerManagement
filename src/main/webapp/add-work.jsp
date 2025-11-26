<!DOCTYPE html>
<html>
<head>
    <title>Add Farmer Work</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #00c6ff, #0072ff);
            padding: 40px;
            color: #fff;
        }

        .container {
            max-width: 500px;
            margin: auto;
            background: white;
            color: #333;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.3);
        }

        h1 {
            text-align: center;
            color: #0072ff;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        input, textarea, select {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border-radius: 8px;
            border: 1px solid #ccc;
            font-size: 15px;
        }

        button {
            margin-top: 15px;
            width: 100%;
            padding: 12px;
            border: none;
            color: white;
            background: #0072ff;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
        }

        button:hover {
            background: #0054c1;
        }

        a {
            color: white;
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
        }
    </style>
</head>

<body>
<div class="container">
    <h1>Add Farmer Work</h1>

    <form action="addWork" method="post">
        <label>Title:</label>
        <input type="text" name="title" required>

        <label>Description:</label>
        <textarea name="description" rows="4" required></textarea>

        <label>Date:</label>
        <input type="date" name="date" required>

        <label>Status:</label>
        <select name="status">
            <option value="Pending">Pending</option>
            <option value="Completed">Completed</option>
        </select>

        <button type="submit">Add Work</button>
    </form>

    <a href="list-work.jsp">Back to List</a>
</div>
</body>
</html>



