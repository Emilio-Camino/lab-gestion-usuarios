<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Actualizar Persona</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="contenedor-principal">
	<h1>Gestión de Usuarios - Actualizar Persona</h1>

	<div class="contenedor-formulario">
		<form method="post" action="ActualizarPersona?&action=editar">
			<div class="campo-formulario">
				<label for="id">Id:</label>
				<input type="text" id="id" name="id" value="${persona.id}" readonly>
			</div>

			<div class="campo-formulario">
				<label for="cedula">Cédula:</label>
				<input type="text" id="cedula" name="cedula" value="${persona.cedula}">
			</div>

			<div class="campo-formulario">
				<label for="nombre">Nombre:</label>
				<input type="text" id="nombre" name="nombre" value="${persona.nombre}">
			</div>

			<div class="campo-formulario">
				<label for="apellido">Apellido:</label>
				<input type="text" id="apellido" name="apellido" value="${persona.apellido}">
			</div>

			<div class="acciones-formulario">
				<a href="listar" class="btn-cancelar">Cancelar</a>
				<input type="submit" value="Guardar" class="btn-guardar">
			</div>
		</form>
	</div>
</div>
</body>
</html>
