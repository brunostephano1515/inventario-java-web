<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Nueva Sucursal</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="contenedor">
<h1>Registrar Nueva Sucursal</h1>
<form action="sucursal" method="POST">
<input type="hidden" name="opcion" value="registrar">
<table>
<tr><td><label>Nombre:</label></td><td><input type="text" name="nombre" required="required"></td></tr>
<tr><td><label>Dirección:</label></td><td><input type="text" name="direccion" required="required"></td></tr>
<tr><td><label>Teléfono:</label></td><td><input type="text" name="telefono" required="required"></td></tr>
<tr><td><label>Estado:</label></td><td>
<select name="estado"><option value="Activo">Activo</option><option value="Inactivo">Inactivo</option></select>
</td></tr>
<tr><td colspan="2"><button type="submit">Registrar</button></td></tr>
</table>
</form>
<br>
<a href="sucursal">&larr; Volver a Gestión de Sucursales</a>
</div>
</body>
</html>