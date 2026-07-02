<%@ page import="sn.gl.gestion_perso_isi_26.entity.Assurance" %>
<%@ page import="java.util.List" %>
<%@ page import="sn.gl.gestion_perso_isi_26.entity.TypeAssurance" %>

<%@include file="../header.jsp"%>
<%--
  Created by IntelliJ IDEA.
  User: pro
  Date: 23/06/2026
  Time: 12:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">


<% List<TypeAssurance> list = (List<TypeAssurance>) request.getAttribute("types");%>

<html>
<head>
    <title>Title</title>
</head>
<body>
<div class="container mt-5">
    <h1> Liste des Types</h1>
    <a class="btn btn-success" href="?action=add">Add</a>
    <table class="table table-bordered">
        <tr>
            <td>Id</td>
            <td>Libelle</td>
        </tr>

        <%
            for (TypeAssurance t : list){
        %>
        <tr>
            <td><%= t.getId() %></td>

            <td><%= t.getLibelle() %></td>
            <td>
                <a class="btn btn-danger"  href="?action=delete&&id=<%=t.getId()%>">Delete</a>
                <a class="btn btn-primary" href="?action=edit&&id=<%=t.getId()%>">Update</a>
            </td>
        </tr>
        <%
            }
        %>


    </table>
</div>
</body>
</html>
