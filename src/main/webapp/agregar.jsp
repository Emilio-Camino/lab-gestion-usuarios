<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agregar Persona</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="contenedor-principal">
	<h1>Gestión de Usuarios - Agregar Persona</h1>

	<div class="contenedor-formulario">
		<form method="post" action="ActualizarPersona?&action=agregar">
			<div class="campo-formulario">
				<label for="id">Id:</label>
				<input type="text" id="id" name="id">
			</div>

			<div class="campo-formulario">
				<label for="cedula">Cédula:</label>
				<input type="text" id="cedula" name="cedula">
			</div>

			<div class="campo-formulario">
				<label for="nombre">Nombre:</label>
				<input type="text" id="nombre" name="nombre">
			</div>

			<div class="campo-formulario">
				<label for="apellido">Apellido:</label>
				<input type="text" id="apellido" name="apellido">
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
