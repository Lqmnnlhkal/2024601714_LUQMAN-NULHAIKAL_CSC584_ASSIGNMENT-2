<%@ page import="java.util.List" %>
<%@ page import="model.ProfileBean" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>

<%
    List<ProfileBean> profileList =
            (List<ProfileBean>) request.getAttribute("profileList");

    String keyword = request.getParameter("keyword");

    if (keyword == null) {
        keyword = "";
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Student Profiles</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">

    <h1>All Student Profiles</h1>

    <form action="ProfileServlet" method="get" class="search-form">

        <input type="text"
               name="keyword"
               value="<%= keyword %>"
               placeholder="Search by Name or Student ID">

        <button type="submit" class="search-button">
            Search
        </button>

        <a href="ProfileServlet" class="reset-link">
            Reset
        </a>
    </form>

    <div class="table-wrapper">

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Student ID</th>
                <th>Program</th>
                <th>Email</th>
                <th>Hobbies</th>
                <th>Introduction</th>
            </tr>

            <% if (profileList != null && !profileList.isEmpty()) { %>

                <% for (ProfileBean profile : profileList) { %>
                    <tr>
                        <td><%= profile.getId() %></td>
                        <td><%= profile.getName() %></td>
                        <td><%= profile.getStudentId() %></td>
                        <td><%= profile.getProgram() %></td>
                        <td><%= profile.getEmail() %></td>
                        <td><%= profile.getHobbies() %></td>
                        <td><%= profile.getIntro() %></td>
                    </tr>
                <% } %>

            <% } else { %>

                <tr>
                    <td colspan="7">No profile found.</td>
                </tr>

            <% } %>
        </table>

    </div>

    <a href="index.html">Back to Profile Form</a>

</div>

</body>
</html>