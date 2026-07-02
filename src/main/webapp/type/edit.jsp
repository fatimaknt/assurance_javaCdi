
<%@ page import="java.util.List" %>
<%@ page import="sn.gl.gestion_perso_isi_26.entity.TypeAssurance" %>
<%@include file="../header.jsp"%>

<%
  TypeAssurance typeAssurance= (TypeAssurance) request.getAttribute("type");
%>
<div class="container mt-5">
  <form action="?action=edit" method="post">
    <input  name="id" value="<%=typeAssurance.getId()%>" hidden/>
    <label for="">Libelle</label>
    <input type="text" class="form-control" name="libelle" value="<%= typeAssurance.getLibelle() %>">
    <button type="submit" class="btn btn-success">Update</button>
  </form>
</div>


</body>
</html>