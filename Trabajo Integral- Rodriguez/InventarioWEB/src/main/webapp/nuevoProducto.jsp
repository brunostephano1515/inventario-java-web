<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nuevo Producto</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="contenedor">
<h1>Registrar Nuevo Producto</h1>
<c:if test="${not empty mensaje}"><p class="mensaje-ok">${mensaje}</p></c:if>
<form action="producto" method="POST">
<input type="hidden" name="opcion" value="registrar">
<table>
<tr><td><label>Nombre:</label></td><td><input type="text" name="nombre" required="required"></td></tr>
<tr><td><label>Precio:</label></td><td><input type="number" step="0.01" name="precio" required="required"></td></tr>
<tr><td><label>Stock:</label></td><td><input type="number" name="stock" required="required"></td></tr>
<tr><td><label>Categoría:</label></td><td>
<select name="idCategoria" required="required">
<c:forEach var="categoria" items="${listaCategorias}">
<option value="${categoria.idCategoria}">${categoria.nombre}</option>
</c:forEach>
</select>
</td></tr>
<tr><td colspan="2"><button type="submit">Registrar</button></td></tr>
</table>
</form>
<br>
<a href="sucursal">&larr; Ir a Gestión de Sucursales</a>
</div>
</body>
</html>