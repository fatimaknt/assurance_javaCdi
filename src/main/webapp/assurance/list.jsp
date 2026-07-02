<%@ page import="sn.gl.gestion_perso_isi_26.entity.Assurance" %>
<%@ page import="java.util.List" %>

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


<% List<Assurance> list = (List<Assurance>) request.getAttribute("assurances");%>

<html>
<head>
    <title>Title</title>
</head>
<body>
<div class="container mt-5">
<h1> Liste des Assurances</h1>
<a class="btn btn-success" href="?action=add">Add</a>
<table class="table table-bordered">
    <tr>
        <td>Id</td>
        <td>Montant</td>
        <td>Nom</td>
        <td>Numero</td>
       <td>Type</td>
    </tr>

    <%
        for (Assurance p : list){
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getMontant() %></td>
        <td><%= p.getNomClient() %></td>
        <td><%= p.getNumero() %></td>
        <td><%= p.getTypeAssurance().getLibelle() %></td>
        <td>
            <a class="btn btn-danger"  href="?action=deleteAssurance&&id=<%=p.getId()%>">Delete</a>
            <a class="btn btn-primary" href="?action=editAssurance&&id=<%=p.getId()%>">Update</a>
        </td>
    </tr>
    <%
        }
    %>


    </table>
</div>
</body>
</html>
