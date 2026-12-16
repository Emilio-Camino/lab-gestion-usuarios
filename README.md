# Gestión de Usuarios
Implementación de Gestión de Usuarios con JDBC.
## ¿Cómo probar esta actvidad?
1. **Levantar la base de datos con Docker** (igualmente dentro de `bd/` está disponible el script de la tabla) :
   ```bash
   docker compose up -d
   ```
   Esto inicia MySQL 8.4 en el puerto `3306` con la base `gestion_usarios` (`admin` / `1234`) y ejecuta el script inicial en `db/init.sql`.
2. **Ejecutar en Eclipse**
   - Importar como **Existing Maven Project**.
   - Ejecutar el proyecto en **Apache Tomcat** y abrir `http://localhost:8080/GestionUsuarios/`.