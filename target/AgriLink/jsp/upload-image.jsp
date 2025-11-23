<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.harvesthub.model.Crop"%>
<%@ page import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Upload Crop</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        form { max-width: 500px; margin: auto; }
        input, select { width: 100%; padding: 8px; margin: 5px 0; }
        button { padding: 10px 15px; background-color: green; color: white; border: none; cursor: pointer; }
        button:hover { background-color: darkgreen; }
    </style>
</head>
<body>
    <h2>Upload New Crop</h2>
    <form action="<%=request.getContextPath()%>/uploadImage" method="post" enctype="multipart/form-data">
        <label for="cropName">Crop Name:</label>
        <input type="text" name="cropName" id="cropName" required>

        <label for="quantity">Quantity (kg):</label>
        <input type="number" name="quantity" id="quantity" required>

        <label for="price">Price (₹ per kg):</label>
        <input type="number" step="0.01" name="price" id="price" required>

        <label for="farmerId">Farmer ID:</label>
        <input type="number" name="farmerId" id="farmerId" required>

        <label for="image">Upload Image:</label>
        <input type="file" name="image" id="image" accept="image/*" required>

        <button type="submit">Upload Crop</button>
    </form>
</body>
</html>
