
 
 <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    com.harvesthub.model.User loggedUser = (com.harvesthub.model.User) session.getAttribute("user");
    String role = (loggedUser != null) ? loggedUser.getRole() : "";
%>
<!DOCTYPE html>
<html>
<head>
    <title>AgriLink Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f0f5f0;
            margin: 0;
            padding: 0;
        }
        header {
            background: #2e7d32;
            color: #fff;
            padding: 20px;
            text-align: center;
        }
        header h1 {
            margin: 0;
        }
        .dashboard-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            padding: 40px 20px;
            gap: 20px;
        }
        .card {
            background: #ffffff;
            width: 200px;
            height: 150px;
            border-radius: 12px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            text-decoration: none;
            color: #2e7d32;
            font-weight: bold;
            font-size: 18px;
            transition: transform 0.2s, box-shadow 0.2s;
        }
        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 16px rgba(0,0,0,0.2);
        }
        .logout-btn {
            display: block;
            width: 120px;
            margin: 30px auto 0;
            text-align: center;
            padding: 10px 0;
            background: #d32f2f;
            color: #fff;
            text-decoration: none;
            border-radius: 6px;
            font-weight: bold;
        }
        .logout-btn:hover {
            background: #9a0007;
        }
      
        
    </style>
</head>
<body>


    <header>
        <h1>Welcome to AgriLink Dashboard 🌱</h1>
        <p>Login successful!</p>
    </header>

    <div class="dashboard-container">

        <!-- Visible to ALL (Admin + Farmer) -->
        <a href="marketplace.jsp" class="card">Marketplace</a>
        <a href="advisory.jsp" class="card">Advisory</a>
        <a href="weather.jsp" class="card">Weather</a>
        <a href="symptom-check.jsp" class="card">Disease Check</a>

      <%--   <!-- FARMER ONLY MODULES -->
        <% if ("farmer".equalsIgnoreCase(role)) { %>
           <!--  <a href="upload-image.jsp" class="card">Upload Image</a> -->
            <a href="symptom-check.jsp" class="card">Disease Check</a>
        <% } %> --%>

        <%-- <!-- ADMIN ONLY (Manage Marketplace) -->
        <% if ("admin".equalsIgnoreCase(role)) { %>
            <a href="marketplace.jsp?edit=true" class="card">Manage Marketplace</a>
        <% } %>
 --%>
    </div>

   <!--  <a href="logout" class="logout-btn">Logout</a> -->
    <a href="<%= request.getContextPath() %>/logout"  class="logout-btn"
   style="background-color: #ff4444; color: white; padding: 8px 15px; border-radius: 6px; text-decoration: none; font-weight: bold;">
   Logout
</a>
    
</body>
</html>
 