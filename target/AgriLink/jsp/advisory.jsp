<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crop Advisory</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        label { font-weight: bold; display: block; margin-top: 10px; }
        textarea { width: 400px; height: 120px; }
        input[type=text] { width: 300px; padding: 6px; }
        button {
            padding: 10px 15px;
            background: #2E8B57;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 10px;
        }
        button:hover { background: #246b43; }
        .result-box {
            margin-top: 20px;
            padding: 15px;
            background: #f3f3f3;
            border-radius: 8px;
            border: 1px solid #ccc;
            white-space: pre-wrap;
            font-size: 15px;
        }
    </style>
</head>
<body>

<h2>Crop Advisory (Real-time)</h2>

<form method="post" action="<%=request.getContextPath()%>/advisory">
    <label>Crop name</label>
    <input type="text" name="crop" placeholder="Onion" required>

    <label>Location / City</label>
    <input type="text" name="city" placeholder="Hyderabad, IN">

    <label>Extra context (optional)</label>
    <textarea name="extra" placeholder="yellow leaves, small spots"></textarea>

    <button type="submit">Get Advisory</button>
</form>

<%
    // MATCHING THE ATTRIBUTE NAME FROM CONTROLLER
    String advisory = (String) request.getAttribute("advisoryText");
    String error = (String) request.getAttribute("error");
%>

<% if (advisory != null) { %>
    <div class="result-box">
        <h3>Advisory Result:</h3>
        <%= advisory %>
    </div>
<% } %>

<% if (error != null) { %>
    <div class="result-box" style="color:red;">
        <h3>Error:</h3>
        <%= error %>
    </div>
<% } %>

</body>
</html>
