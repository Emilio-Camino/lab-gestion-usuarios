<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de Usuarios</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="contenedor-principal">
	<h1>Gestión de Usuarios</h1>

	<div class="contenedor-boton">
		<a href="ActualizarPersona?action=agregar" class="btn-nuevo">+ Nueva Persona</a>
	</div>

	<div class="contenedor-tabla">
		<table class="tabla-usuarios">
			<thead>
				<tr>
					<th>Id</th>
					<th>Cédula</th>
					<th>Nombre</th>
					<th>Apellido</th>
					<th>Acciones</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${personas}" var="p">
				<tr>
					<td>${p.id}</td>
					<td>${p.cedula}</td>
					<td>${p.nombre}</td>
					<td>${p.apellido}</td>
					<td class="acciones">
						<a href="ActualizarPersona?id=${p.id}&action=editar" class="btn-editar">Editar</a>
						<a href="ActualizarPersona?id=${p.id}&action=eliminar" class="btn-eliminar">Eliminar</a>
					</td>
				</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>
</body>
</html>
