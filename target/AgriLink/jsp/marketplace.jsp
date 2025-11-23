<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.harvesthub.model.Crop"%>
<%@ page import="com.harvesthubservice.CropService"%>
<%@ page import="com.harvesthubservice.CropServiceImpl"%>
<%@ page import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Marketplace</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(135deg, #0f3d0f, #1a5c1a, #0f3d0f);
            background-size: 400% 400%;
            animation: bgAnimation 12s ease infinite;
            color: white;
        }

        @keyframes bgAnimation {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        h2 {
            text-align: center;
            margin-top: 25px;
            font-size: 34px;
            text-shadow: 0 0 15px #00ff88;
        }

        .crop-container {
            width: 90%;
            margin: 30px auto;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
            gap: 25px;
        }

        .crop-card {
            padding: 18px;
            border-radius: 14px;
            text-align: center;
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(10px);
            border: 1px solid rgba(255,255,255,0.25);
            box-shadow: 0 8px 20px rgba(0,0,0,0.35);
            transition: transform .25s ease, box-shadow .25s ease;
        }

        .crop-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 12px 28px rgba(0,0,0,0.45);
        }

        .crop-card img {
            width: 100%;
            height: 180px;
            border-radius: 10px;
            object-fit: cover;
            box-shadow: 0 4px 10px rgba(0,0,0,0.4);
            margin-bottom: 12px;
        }

        .crop-card h3 {
            margin: 8px 0;
            font-size: 22px;
            color: #baffc1;
        }

        .crop-card p {
            margin: 5px 0;
            font-size: 15px;
        }

        .label {
            font-weight: bold;
            color: #d2ffd8;
        }
    </style>

</head>

<body>

    <h2>Marketplace</h2>

    <%
        CropService cropService = new CropServiceImpl();
        List<Crop> crops = cropService.getAllCrops();

        if (crops == null || crops.isEmpty()) {
    %>
        <p style="text-align:center; font-size:18px;">No crops available at the moment.</p>
    <%
        } else {
    %>

        <div class="crop-container">
            <% for(Crop crop : crops) { %>

                <div class="crop-card">
                    <h3><%= crop.getCropName() %></h3>

                    <img src="<%= request.getContextPath() + "/" + crop.getImagePath() %>"
                         alt="<%= crop.getCropName() %>">

                    <p><span class="label">Price:</span> ₹<%= crop.getPrice() %> /kg</p>
                    <p><span class="label">Quantity:</span> <%= crop.getQuantity() %> kg</p>
                    <p><span class="label">Farmer ID:</span> <%= crop.getFarmerId() %></p>
                </div>

            <% } %>
        </div>

    <%
        }
    %>

</body>
</html>
