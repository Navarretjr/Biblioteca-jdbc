# Biblioteca JDBC

Aplicación de consola en Java que gestiona una biblioteca (libros y autores) conectándose a PostgreSQL mediante JDBC. Incluye operaciones CRUD completas, relación entre tablas con clave foránea y un menú interactivo.

## Tecnologías

- Java 25
- JDBC
- PostgreSQL
- Maven

## Estructura del proyecto

```
src/main/java/com/dam/ad/
├── app/
│   ├── Main.java                → Consultas básicas de prueba
│   ├── CrudDemo.java            → Menú interactivo con CRUD completo
│   ├── PrepararBaseDatos.java   → Crea las tablas y datos iniciales
│   └── PruebaFk.java           → Prueba de integridad referencial
├── dao/
│   ├── LibroDao.java            → Acceso a datos de libros
│   └── AutorDao.java            → Acceso a datos de autores
├── db/
│   └── Db.java                  → Conexión a PostgreSQL
└── model/
    ├── Libro.java               → Entidad libro
    └── Autor.java               → Entidad autor
```

## Configuración

1. Instala PostgreSQL y crea una base de datos llamada `biblioteca_ad`
2. Copia el archivo de ejemplo de credenciales:
   ```bash
   cp src/main/resources/db.properties.example.properties src/main/resources/db.properties
   ```
3. Edita `db.properties` con tu usuario y contraseña de PostgreSQL
4. Ejecuta `PrepararBaseDatos.java` para crear las tablas e insertar datos
5. Ejecuta `CrudDemo.java` para usar el menú interactivo

## Funcionalidades

- Listar todos los libros y autores
- Buscar libros por autor
- Añadir, actualizar y eliminar libros y autores
- Validación de integridad referencial (clave foránea autor_id)
