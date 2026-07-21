<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Actualizar Sucursal</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="contenedor">
<h1>Actualizar Sucursal</h1>
<form action="sucursal" method="POST">
<input type="hidden" name="opcion" value="actualizar">
<input type="hidden" name="idSucursal" value="${sucursal.idSucursal}">
<table>
<tr><td><label>Nombre:</label></td><td><input type="text" name="nombre" value="${sucursal.nombre}" required="required"></td></tr>
<tr><td><label>Dirección:</label></td><td><input type="text" name="direccion" value="${sucursal.direccion}" required="required"></td></tr>
<tr><td><label>Teléfono:</label></td><td><input type="text" name="telefono" value="${sucursal.telefono}" required="required"></td></tr>
<tr><td><label>Estado:</label></td><td>
<select name="estado">
<option value="Activo" ${sucursal.estado == 'Activo' ? 'selected' : ''}>Activo</option>
<option value="Inactivo" ${sucursal.estado == 'Inactivo' ? 'selected' : ''}>Inactivo</option>
</select>
</td></tr>
<tr><td colspan="2"><button type="submit">Actualizar</button></td></tr>
</table>
</form>
<br>
<a href="sucursal">&larr; Volver a Gestión de Sucursales</a>
</div>
</body>
</html>