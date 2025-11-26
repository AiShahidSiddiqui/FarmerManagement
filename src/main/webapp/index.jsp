<!DOCTYPE html>
<html>
<head>
    <title>Welcome to Farmer Management System</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #a8e063, #56ab2f); /* Green Gradient */
            height: 100vh;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            color: #fff;
        }

        .container {
            background: white;
            color: #333;
            padding: 40px;
            width: 420px;
            border-radius: 20px;
            text-align: center;
            box-shadow: 0 6px 25px rgba(0,0,0,0.25);
        }

        h1 {
            color: #56ab2f;
            margin-bottom: 20px;
        }

        .btn {
            display: inline-block;
            padding: 15px 30px;
            background: #56ab2f;
            color: white;
            border-radius: 10px;
            text-decoration: none;
            font-size: 20px;
            font-weight: bold;
            margin-top: 20px;
            transition: 0.3s ease;
        }

        .btn:hover {
            background: #3d7f1d;
        }
    </style>
</head>

<body>

<div class="container">
    <h1>Welcome to Farmer Management System</h1>
    <p>Manage your farmer tasks easily and efficiently.</p>

    <a href="add-work.jsp" class="btn">Go</a>
</div>

</body>
</html>
