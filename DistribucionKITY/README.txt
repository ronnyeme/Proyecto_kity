============================================================
            SISTEMA DE PRÉSTAMOS KITY
============================================================

REQUISITOS
------------------------------------------------------------

Para ejecutar el Sistema de Préstamos KITY se requiere:

1. Windows.
2. Java 25 o superior compatible.
3. MySQL Server.
4. Tener el servicio de MySQL iniciado.


============================================================
INSTALACIÓN DE LA BASE DE DATOS
============================================================

El archivo de la base de datos se encuentra en:

bd\bd_kity.sql

Para instalar la base de datos:

1. Abrir MySQL.

2. Crear la base de datos si todavía no existe:

   CREATE DATABASE bd_kity
   CHARACTER SET utf8mb4
   COLLATE utf8mb4_unicode_ci;

3. Salir de MySQL.

4. Desde CMD importar el archivo:

   mysql -u root -p bd_kity < bd\bd_kity.sql

   Si "mysql" no está agregado al PATH de Windows,
   utilizar la ruta completa de mysql.exe.


============================================================
EJECUTAR KITY
============================================================

Abrir CMD dentro de la carpeta del sistema y ejecutar:

   java -jar KITY.jar

También puede crearse un acceso directo para facilitar
la ejecución del sistema.


============================================================
CARPETA DE REPORTES
============================================================

Los documentos PDF generados por el sistema se almacenan
en la carpeta:

   reportes\


============================================================
BASE DE DATOS
============================================================

Base de datos:

   bd_kity

El archivo bd\bd_kity.sql contiene la estructura necesaria
para instalar la base de datos del sistema.


============================================================
IMPORTANTE
============================================================

No eliminar:

- KITY.jar
- carpeta bd
- carpeta reportes

MySQL debe estar iniciado antes de ejecutar KITY.

============================================================

============================================================
CONFIGURACIÓN DE MYSQL
============================================================

El archivo:

    config.properties

contiene la configuración de conexión a MySQL.

Ejemplo:

    db.url=jdbc:mysql://localhost:3306/bd_kity
    db.usuario=root
    db.password=sistemas

Si MySQL utiliza otra contraseña, modificar únicamente:

    db.password=

No es necesario recompilar KITY después de cambiar
config.properties.

IMPORTANTE:

KITY.jar y config.properties deben permanecer en la
misma carpeta.