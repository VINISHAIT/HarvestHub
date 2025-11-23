<%-- 
 
 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crop Advisory</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f4f9f4;
            padding: 40px;
        }

        .container {
            width: 650px;
            margin: auto;
            background: #fff;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            padding: 25px;
        }

        h2 {
            background: linear-gradient(to right, #00796b, #26a69a);
            color: white;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            font-weight: 600;
            display: block;
            margin-top: 10px;
        }

        input, textarea {
            width: 95%;
            padding: 10px;
            border-radius: 8px;
            border: 1px solid #bbb;
            margin-top: 5px;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #00796b;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            margin-top: 20px;
            cursor: pointer;
        }

        button:hover { background: #00695c; }

        .result-box {
            background: #e0f2f1;
            padding: 18px;
            margin-top: 20px;
            border-left: 5px solid #00796b;
            border-radius: 10px;
            white-space: pre-wrap;
        }

        .error {
            background: #ffebee;
            border-left: 5px solid #d32f2f;
            color: #b71c1c;
        }
    </style>
</head>
<body>

<div class="container">

    <h2>🌾 Real-Time Crop Advisory</h2>

    <form action="<%=request.getContextPath()%>/advisory" method="post">
        <label>Crop Name</label>
        <input type="text" name="crop" required>

        <label>Location (City)</label>
        <input type="text" name="city">

        <label>Extra context (optional)</label>
        <textarea name="extra"></textarea>

        <button type="submit">Get Advisory</button>
    </form>

    <%
        String advisory = (String) request.getAttribute("advisoryText");
        String error = (String) request.getAttribute("error");
    %>

    <% if (advisory != null) { %>
        <div class="result-box">
            <h3>📌 Advisory Result</h3>
            <%= advisory %>
        </div>
    <% } %>

    <% if (error != null) { %>
        <div class="result-box error"><%= error %></div>
    <% } %>

</div>

</body>
</html>
 
  --%>
  
 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crop Advisory</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: #f4f9f4;
            padding: 40px;
        }

        .container {
            width: 650px;
            margin: auto;
            background: #fff;
            border-radius: 15px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
            padding: 25px;
            position: relative;
        }

        /* Back Button */
        #backBtn {
            position: absolute;
            top: 20px;
            left: 20px;
            padding: 10px 15px;
            background-color: #00796b;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }
        #backBtn:hover {
            background-color: #00695c;
        }

        h2 {
            background: linear-gradient(to right, #00796b, #26a69a);
            color: white;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
        }

        label {
            font-weight: 600;
            display: block;
            margin-top: 10px;
        }

        input, textarea {
            width: 95%;
            padding: 10px;
            border-radius: 8px;
            border: 1px solid #bbb;
            margin-top: 5px;
        }

        button.submit-btn {
            width: 100%;
            padding: 12px;
            background: #00796b;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            margin-top: 20px;
            cursor: pointer;
        }
        button.submit-btn:hover { background: #00695c; }

        .result-box {
            background: #e0f2f1;
            padding: 18px;
            margin-top: 20px;
            border-left: 5px solid #00796b;
            border-radius: 10px;
            white-space: pre-wrap;
        }

        .error {
            background: #ffebee;
            border-left: 5px solid #d32f2f;
            color: #b71c1c;
        }
    </style>
</head>
<body>

<!-- Back Button -->
    <button id="backBtn" onclick="goBack()">← Back</button>

<div class="container">

    
    <h2>🌾 Real-Time Crop Advisory</h2>

    <form action="<%=request.getContextPath()%>/advisory" method="post">
        <label>Crop Name</label>
        <input type="text" name="crop" required>

        <label>Location (City)</label>
        <input type="text" name="city">

        <label>Extra context (optional)</label>
        <textarea name="extra"></textarea>

        <button type="submit" class="submit-btn">Get Advisory</button>
    </form>

    <%
        String advisory = (String) request.getAttribute("advisoryText");
        String error = (String) request.getAttribute("error");
    %>

    <% if (advisory != null) { %>
        <div class="result-box">
            <h3>📌 Advisory Result</h3>
            <%= advisory %>
        </div>
    <% } %>

    <% if (error != null) { %>
        <div class="result-box error"><%= error %></div>
    <% } %>

</div>

<script>
function goBack() {
    if (document.referrer) {
        window.history.back();
    } else {
        window.location.href = '<%= request.getContextPath() %>/jsp/dashboard.jsp';
    }
}
</script>

</body>
</html>
  