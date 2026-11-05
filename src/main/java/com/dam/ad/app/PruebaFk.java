package com.dam.ad.app;

import com.dam.ad.dao.LibroDao;
import com.dam.ad.model.Libro;

import java.sql.SQLException;

public class PruebaFk {

    public static void main(String[] args) {

        LibroDao libroDao = new LibroDao();

        // autor_id 9999 no existe en la tabla autor
        Libro libro = new Libro("Libro de prueba", "9789999999999", 2000, true, 9999);

        try {
            libroDao.insert(libro);
            System.out.println("MAL: PostgreSQL ha aceptado un autor inexistente.");
        } catch (RuntimeException e) {
            System.out.println("BIEN: PostgreSQL rechazó la operación.");
            if (e.getCause() instanceof SQLException sql) {
                System.out.println("SQLState: " + sql.getSQLState());
                System.out.println("Mensaje: " + sql.getMessage());
            }
        }
    }
}