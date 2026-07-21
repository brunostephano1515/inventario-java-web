<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de Sucursales</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="contenedor">
<h1>Gestión de Sucursales - TecnoStock</h1>
<h2>Filtro de Búsqueda</h2>
<form id="formBusqueda">
<label for="nombre">Nombre:</label><br>
<input type="text" id="nombre" name="nombre" placeholder="Ej: San Isidro">
<button type="submit">Buscar</button>
</form>
<h2>Resultados de Búsqueda</h2>
<table>
<thead>
<tr><th>Código</th><th>Nombre</th><th>Dirección</th><th>Teléfono</th><th>Estado</th><th>Acciones</th></tr>
</thead>
<tbody id="tablaSucursales"></tbody>
</table>
<br>
<form action="sucursal" method="GET">
<input type="hidden" name="opcion" value="nuevo">
<button type="submit">+ Nueva Sucursal</button>
</form>
</div>
<script type="text/javascript">
document.addEventListener("DOMContentLoaded", function () { buscarSucursales(""); });
document.getElementById("formBusqueda").addEventListener("submit", function (e) {
e.preventDefault();
let nombre = document.getElementById("nombre").value;
buscarSucursales(nombre);
});
function buscarSucursales(nombre) {
fetch("sucursal?opcion=buscarPorNombre&nombre=" + encodeURIComponent(nombre))
.then(response => response.json())
.then(data => {
let tabla = document.getElementById("tablaSucursales");
let filas = "";
data.forEach(sucursal => {
filas += "<tr>" +
"<td>" + sucursal.idSucursal + "</td>" +
"<td>" + sucursal.nombre + "</td>" +
"<td>" + sucursal.direccion + "</td>" +
"<td>" + sucursal.telefono + "</td>" +
"<td>" + sucursal.estado + "</td>" +
"<td>" +
"<a href='sucursal?opcion=editar&id=" + sucursal.idSucursal + "'>Editar</a> | " +
"<a href='sucursal?opcion=eliminar&id=" + sucursal.idSucursal + "' onclick='return confirm(\"¿Eliminar sucursal?\")'>Eliminar</a>" +
"</td></tr>";
});
tabla.innerHTML = filas;
})
.catch(error => console.error(error));
}
</script>
</body>
</html>