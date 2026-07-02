<%@include file="../header.jsp"%>

<div class="container mt-5">
    <form action="${pageContext.request.contextPath}/types" method="post">
        <input type="hidden" name="action" value="addType">
        <label for="">Libelle</label>
        <input type="text" class="form-control" name="libelle">

        <button type="submit" class="btn btn-success">Save</button>
    </form>
</div>


</body>
</html>