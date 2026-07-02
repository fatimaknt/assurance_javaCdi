
<%@ page import="java.util.List" %>
<%@ page import="sn.gl.gestion_perso_isi_26.entity.TypeAssurance" %>
<%@include file="../header.jsp"%>

<%
    List<TypeAssurance> types = (List<TypeAssurance>) request.getAttribute("types");
%>
<div class="container mt-5">
    <form action="${pageContext.request.contextPath}/assurance" method="post">
        <input type="hidden" name="action" value="add">
        <label for="">Nom client</label>
        <input type="text" class="form-control" name="nom">
        <label for="">Numero</label>
        <input type="text" class="form-control" name="numero">
        <label for="">Montant</label>
        <input type="text" class="form-control" name="montant">
        <label for="">Type</label>
        <select name="type_id" id="" class="form-control">
            <% for (TypeAssurance t : types) { %>
            <option value="<%= t.getId()%>"><%= t.getLibelle() %></option>
            <% } %>

        </select>

        <button type="submit" class="btn btn-success">Save</button>
    </form>
</div>


</body>
</html>