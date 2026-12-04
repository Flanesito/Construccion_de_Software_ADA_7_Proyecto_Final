# Sistema de Cine Premier

Aplicación de escritorio en Java Swing con persistencia en MySQL, estructurada en capas (`config`, `model`, `dao`, `service`, `gui`, `test`).

## Requisitos previos
- **Java JDK** (17 o superior recomendado).
- **MySQL** (ej. XAMPP con servicio MySQL activo).
- **Dependencias en `lib/`:** Conector JDBC para MySQL y JUnit 5.

## Configuración de la base de datos
1. Inicia el servicio de **MySQL**.
2. Abre la carpeta `sql/`, copia el contenido del script y ejecútalo en tu gestor de MySQL (como phpMyAdmin) para crear la base de datos y las tablas.
3. Si tu servidor usa una contraseña o puerto distinto a `3306`, actualiza las credenciales en `src/config/ConexionDB.java`.

## Ejecución
- **Programa principal:** Abrir y ejecutar `src/gui/MenuPrincipal.java`.
- **Pruebas unitarias:** Ejecutar los tests en `src/test/` mediante JUnit 5 (panel de Testing en VS Code).