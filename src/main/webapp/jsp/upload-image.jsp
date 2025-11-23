<%-- 
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.agrilink.model.Crop"%>
<%@ page import="com.agrilink.service.CropService"%>
<%@ page import="com.agrilink.service.CropServiceImpl"%>

<%
    String mode = request.getParameter("mode");   // "create" or "edit"
    String cropId = request.getParameter("id");

    CropService cropService = new CropServiceImpl();
    Crop crop = null;

    if ("edit".equalsIgnoreCase(mode) && cropId != null) {
        crop = cropService.getCropById(Integer.parseInt(cropId));
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= (crop != null ? "Update Crop" : "Upload Crop") %></title>

    <style>
        body { font-family: Arial; background: #f1f8f1; margin: 0; }
        h2 {
            text-align: center; padding: 20px;
            background: #2e7d32; color: white; margin: 0;
        }
        form {
            max-width: 500px; margin: 30px auto;
            background: white; padding: 25px;
            border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.25);
        }
        label { font-weight: bold; margin-top: 10px; display: block; }
        input {
            width: 100%; padding: 10px; margin-top: 4px;
            border-radius: 6px; border: 1px solid #aaa;
        }
        button {
            width: 100%; padding: 12px;
            background: #2e7d32; color: white;
            border: none; border-radius: 8px; margin-top: 20px;
            font-size: 16px; font-weight: bold; cursor: pointer;
        }
        .current-img img {
            width: 200px; border-radius: 10px; margin-top: 10px;
        }
    </style>
</head>

<body>

<h2><%= (crop != null ? "Update Crop" : "Upload New Crop") %></h2>

<form action="<%=request.getContextPath()%>/CropController" method="post" enctype="multipart/form-data">

    <% if (crop != null) { %>
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="cropId" value="<%= crop.getCropId() %>">
        <input type="hidden" name="existingImage" value="<%= crop.getImagePath() %>">
    <% } else { %>
        <input type="hidden" name="action" value="create">
    <% } %>


    <label>Crop Name:</label>
    <input type="text" name="cropName"
           value="<%= (crop != null ? crop.getCropName() : "") %>" required>

    <label>Quantity (kg):</label>
    <input type="number" name="quantity"
           value="<%= (crop != null ? crop.getQuantity() : "") %>" required>

    <label>Price (₹ per kg):</label>
    <input type="number" step="0.01" name="price"
           value="<%= (crop != null ? crop.getPrice() : "") %>" required>

    <label>Farmer ID:</label>
    <input type="number" name="farmerId"
           value="<%= (crop != null ? crop.getFarmerId() : "") %>" required>

    <label>Upload Image:</label>
    <input type="file" name="image" accept="image/*"
           <%= (crop == null ? "required" : "") %> >

    <% if (crop != null) { %>
        <div class="current-img">
            <p><b>Current Image:</b></p>
            <img src="<%= request.getContextPath() + "/" + crop.getImagePath() %>">
        </div>
    <% } %>

    <button type="submit"><%= (crop != null ? "Update Crop" : "Upload Crop") %></button>

</form>

</body>
</html>
 --%>
 
 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.agrilink.model.Crop"%>
<%@ page import="com.agrilink.service.CropService"%>
<%@ page import="com.agrilink.service.CropServiceImpl"%>

<%
    String mode = request.getParameter("mode");   // "create" or "edit"
    String cropId = request.getParameter("id");

    CropService cropService = new CropServiceImpl();
    Crop crop = null;

    if ("edit".equalsIgnoreCase(mode) && cropId != null) {
        crop = cropService.getCropById(Integer.parseInt(cropId));
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= (crop != null ? "Update Crop" : "Upload Crop") %></title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f1f8f1;
            margin: 0;
        }

        /* Back Button */
        #backBtn {
            position: fixed;
            top: 20px;
            left: 20px;
            padding: 6px 10px;
            font-size: 13px;
            background-color: #2e7d32;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            z-index: 1000;
            font-weight: bold;
            display: inline-block;
            width: auto;
            white-space: nowrap;
        }
        #backBtn:hover {
            background-color: #1b5e20;
        }

        /* Container for Form */
        .container {
            max-width: 500px;
            margin: 80px auto 40px; /* space from top for back button */
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.25);
        }

        h2 {
            text-align: center;
            margin-top: 0;
            color: #2e7d32;
        }

        label {
            font-weight: bold;
            margin-top: 10px;
            display: block;
        }

        input {
            width: 100%;
            padding: 10px;
            margin-top: 4px;
            border-radius: 6px;
            border: 1px solid #aaa;
        }

        .current-img img {
            width: 200px;
            border-radius: 10px;
            margin-top: 10px;
        }

        button.submit-btn {
            width: 100%;
            padding: 12px;
            background: #2e7d32;
            color: white;
            border: none;
            border-radius: 8px;
            margin-top: 20px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        button.submit-btn:hover {
            background: #1b5e20;
        }
    </style>
</head>
<body>

<!-- Back Button -->
<button id="backBtn" onclick="goBack()">← Back</button>

<!-- Form Container -->
<div class="container">
    <h2><%= (crop != null ? "Update Crop" : "Upload New Crop") %></h2>

    <form action="<%=request.getContextPath()%>/CropController" method="post" enctype="multipart/form-data">

        <% if (crop != null) { %>
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="cropId" value="<%= crop.getCropId() %>">
            <input type="hidden" name="existingImage" value="<%= crop.getImagePath() %>">
        <% } else { %>
            <input type="hidden" name="action" value="create">
        <% } %>

        <label>Crop Name:</label>
        <input type="text" name="cropName"
               value="<%= (crop != null ? crop.getCropName() : "") %>" required>

        <label>Quantity (kg):</label>
        <input type="number" name="quantity"
               value="<%= (crop != null ? crop.getQuantity() : "") %>" required>

        <label>Price (₹ per kg):</label>
        <input type="number" step="0.01" name="price"
               value="<%= (crop != null ? crop.getPrice() : "") %>" required>

        <label>Farmer ID:</label>
        <input type="number" name="farmerId"
               value="<%= (crop != null ? crop.getFarmerId() : "") %>" required>

        <label>Upload Image:</label>
        <input type="file" name="image" accept="image/*"
               <%= (crop == null ? "required" : "") %> >

        <% if (crop != null) { %>
            <div class="current-img">
                <p><b>Current Image:</b></p>
                <img src="<%= request.getContextPath() + "/" + crop.getImagePath() %>">
            </div>
        <% } %>

        <button type="submit" class="submit-btn"><%= (crop != null ? "Update Crop" : "Upload Crop") %></button>

    </form>
</div>

<script>
function goBack() {
    if (document.referrer) {
        window.history.back();
    } else {
        window.location.href = '<%= request.getContextPath() %>/jsp/marketplace.jsp';
    }
}
</script>

</body>
</html>
 