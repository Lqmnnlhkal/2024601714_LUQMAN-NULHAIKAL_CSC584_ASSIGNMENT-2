<%@page import="model.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    ProfileBean profile =
            (ProfileBean) request.getAttribute("profile");

    if (profile == null) {
        response.sendRedirect("index.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Personal Profile Result</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="profile-card">

    <h1>My Personal Profile</h1>

    <div class="info">
        <p><strong>Name:</strong> <%= profile.getName() %></p>
        <p><strong>Student ID:</strong> <%= profile.getStudentId() %></p>
        <p><strong>Program:</strong> <%= profile.getProgram() %></p>
        <p><strong>Email:</strong> <%= profile.getEmail() %></p>
        <p><strong>Hobbies:</strong> <%= profile.getHobbies() %></p>

        <p><strong>Short Self-Introduction:</strong></p>

        <p class="intro">
            <%= profile.getIntro() %>
        </p>
    </div>

    <a href="index.html">Back to Form</a>
    <a href="ProfileServlet">View All Profiles</a>

</div>

</body>
</html>