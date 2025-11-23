<%-- 
 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.agrilink.model.Crop"%>
<%@ page import="com.agrilink.model.User"%>
<%@ page import="com.agrilink.service.CropService"%>
<%@ page import="com.agrilink.service.CropServiceImpl"%>
<%@ page import="java.util.*"%>

<%
    User loggedUser = (User) session.getAttribute("user");
    String role = (loggedUser != null) ? loggedUser.getRole() : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Marketplace</title>

    <style>
        body {
            margin: 0; padding: 0; font-family: 'Segoe UI';
            background: linear-gradient(135deg, #0f3d0f, #1a5c1a, #0f3d0f);
            background-size: 400% 400%; animation: bg 12s ease infinite;
            color: white;
        }
        @keyframes bg {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        h2 { text-align: center; margin: 25px; font-size: 34px; text-shadow: 0 0 15px #00ff88; }

        .admin-actions {
            text-align: center; margin: 20px 0;
        }

        .admin-btn {
            display: inline-block; padding: 10px 20px;
            background: #ffcc00; color: black;
            margin: 5px; border-radius: 6px;
            text-decoration: none; font-weight: bold;
            box-shadow: 0 4px 8px rgba(0,0,0,0.3);
            transition: 0.2s;
        }

        .admin-btn:hover {
            background: #ffdd33; transform: translateY(-2px);
        }

        .delete-btn { background: #ff4444; color: white; }
        .delete-btn:hover { background: #ff6666; }

        .crop-container {
            width: 90%; margin: 30px auto;
            display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
            gap: 25px;
        }

        .crop-card {
            padding: 18px; border-radius: 14px; text-align: center;
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255,255,255,0.25);
            transition: transform .25s ease, box-shadow .25s ease;
        }

        .crop-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 12px 28px rgba(0,0,0,0.45);
        }

        .crop-card img {
            width: 100%; height: 180px;
            border-radius: 10px; object-fit: cover;
        }

        .crop-card h3 { margin: 8px 0; color: #baffc1; font-size: 22px; }
        .crop-card p { margin: 5px 0; font-size: 15px; }
        .label { font-weight: bold; color: #d2ffd8; }
    </style>

</head>
<body>

<h2>Marketplace</h2>

<% if ("admin".equalsIgnoreCase(role)) { %>
    <div class="admin-actions">
        <a href="<%= request.getContextPath() %>/jsp/upload-image.jsp" class="admin-btn">
            + Add New Crop
        </a>
    </div>
<% } %>

<%
    CropService cropService = new CropServiceImpl();
    List<Crop> crops = cropService.getAllCrops();
%>

<div class="crop-container">
<%
    for (Crop crop : crops) {
%>
    <div class="crop-card">
        <h3><%= crop.getCropName() %></h3>
        <img src="<%= request.getContextPath() + "/" + crop.getImagePath() %>" alt="<%= crop.getCropName() %>">
        <p><span class="label">Price:</span> ₹<%= crop.getPrice() %>/kg</p>
        <p><span class="label">Quantity:</span> <%= crop.getQuantity() %> kg</p>
        <p><span class="label">Farmer ID:</span> <%= crop.getFarmerId() %></p>

        <% if ("admin".equalsIgnoreCase(role)) { %>
            <a href="<%= request.getContextPath() %>/CropController?action=edit&mode=edit&id=<%= crop.getCropId() %>"
               class="admin-btn">Edit</a>
            <a href="<%= request.getContextPath() %>/CropController?action=delete&cropId=<%= crop.getCropId() %>"
               class="admin-btn delete-btn" onclick="return confirm('Are you sure you want to delete this crop?');">
               Delete
            </a>
        <% } %>
    </div>
<%
    }
%>
</div>

</body>
</html>
 --%>
 
 
 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.agrilink.model.Crop"%>
<%@ page import="com.agrilink.model.User"%>
<%@ page import="com.agrilink.service.CropService"%>
<%@ page import="com.agrilink.service.CropServiceImpl"%>
<%@ page import="java.util.*"%>

<%
    User loggedUser = (User) session.getAttribute("user");
    String role = (loggedUser != null) ? loggedUser.getRole() : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Marketplace</title>

    <style>
        body {
            margin: 0; padding: 0; font-family: 'Segoe UI';
            background: linear-gradient(135deg, #0f3d0f, #1a5c1a, #0f3d0f);
            background-size: 400% 400%; animation: bg 12s ease infinite;
            color: white;
        }
        @keyframes bg {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        h2 { text-align: center; margin: 25px; font-size: 34px; text-shadow: 0 0 15px #00ff88; }

        /* Back Button Style */
        #backBtn {
            position: fixed;
            top: 20px;
            left: 20px;
            padding: 10px 15px;
            background-color: #2e7d32;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            z-index: 1000;
            font-weight: bold;
        }
        #backBtn:hover {
            background-color: #1b5e20;
        }

        .admin-actions {
            text-align: center; margin: 20px 0;
        }

        .admin-btn {
            display: inline-block; padding: 10px 20px;
            background: #ffcc00; color: black;
            margin: 5px; border-radius: 6px;
            text-decoration: none; font-weight: bold;
            box-shadow: 0 4px 8px rgba(0,0,0,0.3);
            transition: 0.2s;
        }

        .admin-btn:hover {
            background: #ffdd33; transform: translateY(-2px);
        }

        .delete-btn { background: #ff4444; color: white; }
        .delete-btn:hover { background: #ff6666; }

        .crop-container {
            width: 90%; margin: 30px auto;
            display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
            gap: 25px;
        }

        .crop-card {
            padding: 18px; border-radius: 14px; text-align: center;
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255,255,255,0.25);
            transition: transform .25s ease, box-shadow .25s ease;
        }

        .crop-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 12px 28px rgba(0,0,0,0.45);
        }

        .crop-card img {
            width: 100%; height: 180px;
            border-radius: 10px; object-fit: cover;
        }

        .crop-card h3 { margin: 8px 0; color: #baffc1; font-size: 22px; }
        .crop-card p { margin: 5px 0; font-size: 15px; }
        .label { font-weight: bold; color: #d2ffd8; }
    </style>
</head>
<body>

<!-- Back Button -->
<button id="backBtn" onclick="goBack()">← Back</button>

<h2>Marketplace</h2>

<% if ("admin".equalsIgnoreCase(role)) { %>
    <div class="admin-actions">
        <a href="<%= request.getContextPath() %>/jsp/upload-image.jsp" class="admin-btn">
            + Add New Crop
        </a>
    </div>
<% } %>

<%
    CropService cropService = new CropServiceImpl();
    List<Crop> crops = cropService.getAllCrops();
%>

<div class="crop-container">
<%
    for (Crop crop : crops) {
%>
    <div class="crop-card">
        <h3><%= crop.getCropName() %></h3>
        <img src="<%= request.getContextPath() + "/" + crop.getImagePath() %>" alt="<%= crop.getCropName() %>">
        <p><span class="label">Price:</span> ₹<%= crop.getPrice() %>/kg</p>
        <p><span class="label">Quantity:</span> <%= crop.getQuantity() %> kg</p>
        <p><span class="label">Farmer ID:</span> <%= crop.getFarmerId() %></p>

        <% if ("admin".equalsIgnoreCase(role)) { %>
            <a href="<%= request.getContextPath() %>/CropController?action=edit&mode=edit&id=<%= crop.getCropId() %>"
               class="admin-btn">Edit</a>
            <a href="<%= request.getContextPath() %>/CropController?action=delete&cropId=<%= crop.getCropId() %>"
               class="admin-btn delete-btn" onclick="return confirm('Are you sure you want to delete this crop?');">
               Delete
            </a>
        <% } %>
    </div>
<%
    }
%>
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
 