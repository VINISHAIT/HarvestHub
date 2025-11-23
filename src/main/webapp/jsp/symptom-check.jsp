<%-- 
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Disease Detection</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f0f7f0;
            padding: 40px;
        }

        .container {
            width: 550px;
            margin: auto;
            background: #fff;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }

        h2 {
            background: linear-gradient(to right, #558b2f, #8bc34a);
            color: white;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            margin-top: 10px;
            display: block;
            font-weight: 600;
        }

        input, textarea {
            width: 95%;
            padding: 10px;
            margin-top: 8px;
            border-radius: 8px;
            border: 1px solid #999;
        }

        button {
            width: 100%;
            padding: 12px;
            font-size: 16px;
            background: #558b2f;
            color: white;
            border: none;
            border-radius: 8px;
            margin-top: 18px;
            cursor: pointer;
        }

        button:hover { background: #33691e; }
    </style>
</head>
<body>

<div class="container">

<h2>🧪 Crop Disease Detection</h2>

<form action="<%=request.getContextPath()%>/diseaseCheck" method="post">
    <label>Crop Name</label>
    <input type="text" name="crop" required>

    <label>Location / City</label>
    <input type="text" name="city">

    <label>Observed Symptoms</label>
    <textarea name="symptoms" required></textarea>

    <button type="submit">Detect Disease</button>
</form>

</div>

</body>
</html>
 --%>
 
 
 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Disease Detection</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f0f7f0;
            padding: 40px;
        }

        #backBtn {
            padding: 10px 15px;
            background-color: #558b2f;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
            margin-bottom: 15px;
        }

        #backBtn:hover { background-color: #33691e; }

        .container {
            width: 550px;
            margin: auto;
            background: #fff;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }

        h2 {
            background: linear-gradient(to right, #558b2f, #8bc34a);
            color: white;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            margin-top: 10px;
            display: block;
            font-weight: 600;
        }

        input, textarea {
            width: 95%;
            padding: 10px;
            margin-top: 8px;
            border-radius: 8px;
            border: 1px solid #999;
        }

        button.submit-btn {
            width: 100%;
            padding: 12px;
            font-size: 16px;
            background: #558b2f;
            color: white;
            border: none;
            border-radius: 8px;
            margin-top: 18px;
            cursor: pointer;
        }

        button.submit-btn:hover { background: #33691e; }
    </style>

    <script>
        function goBack() {
            window.history.back();
        }
    </script>
</head>
<body>

<!-- Back Button -->
<button id="backBtn" onclick="goBack()">← Back</button>

<div class="container">
    <h2>🧪 Crop Disease Detection</h2>

    <form action="<%=request.getContextPath()%>/diseaseCheck" method="post">
        <label>Crop Name</label>
        <input type="text" name="crop" required>

        <label>Location / City</label>
        <input type="text" name="city">

        <label>Observed Symptoms</label>
        <textarea name="symptoms" required></textarea>

        <button type="submit" class="submit-btn">Detect Disease</button>
    </form>
</div>

</body>
</html>
 