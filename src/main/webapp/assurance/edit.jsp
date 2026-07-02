
<%@ page import="java.util.List" %>
<%@ page import="sn.gl.gestion_perso_isi_26.entity.TypeAssurance" %>
<%@ page import="sn.gl.gestion_perso_isi_26.entity.Assurance" %>
<%@include file="../header.jsp"%>

<%
    List<TypeAssurance> types = (List<TypeAssurance>) request.getAttribute("types");

    Assurance assurance= (Assurance) request.getAttribute("assurance");
%>
<div class="container mt-5">
    <form action="?action=updateAssurance" method="post">
        <input  name="id" value="<%=assurance.getId()%>" hidden/>
        <label for="">Nom client</label>
        <input type="text" class="form-control" name="nom" value="<%= assurance.getNomClient() %>">
        <label for="">Numero</label>
        <input type="text" class="form-control" name="numero" value="<%= assurance.getNumero()%>">
        <label for="">Montant</label>
        <input type="text" class="form-control" name="montant" value="<%= assurance.getMontant()%>">
        <label for="">Type</label>
        <select name="type_id" class="form-control" required>
            <%
                Integer currentTypeId = assurance.getTypeAssurance() != null ?
                        assurance.getTypeAssurance().getId() : null;
                for (TypeAssurance t : types) {
            %>
            <option value="<%= t.getId() %>"
                    <%= (currentTypeId != null && currentTypeId == t.getId()) ? "selected" : "" %>>
                <%= t.getLibelle() %>
            </option>
            <% } %>
        </select>

        <button type="submit" class="btn btn-success">Update</button>
    </form>
</div>


</body>
</html>