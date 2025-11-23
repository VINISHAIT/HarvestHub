<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Disease Check</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input, textarea { width: 300px; padding: 8px; }
        button { margin-top: 15px; padding: 10px 15px; background: #2e7d32; color: white; border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background: #246b43; }
    </style>
</head>
<body>
<h2>Disease Detection</h2>
<form method="post" action="<%=request.getContextPath()%>/diseaseCheck">
    <label>Crop Name</label>
    <input type="text" name="crop" required>
    <label>Location / City</label>
    <input type="text" name="city">
    <label>Observed Symptoms</label>
    <textarea name="symptoms" placeholder="yellowing leaves, black spots" required></textarea>
    <button type="submit">Detect Disease</button>
</form>
</body>
</html>