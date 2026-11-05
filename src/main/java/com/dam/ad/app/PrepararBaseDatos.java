package com.dam.ad.app;

import com.dam.ad.db.Db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PrepararBaseDatos {

    public static void main(String[] args) {
        // Pares ISBN -> nombre del autor (pon los ISBN reales de tu tabla libro)
        String[][] asignaciones = {
                {"9780000000001", "J. R. R. Tolkien"},
                {"9780000000002", "J. K. Rowling"},
                {"9780000000003", "Ken Follett"}
        };
        String[] autores = {"J. R. R. Tolkien", "J. K. Rowling", "Ken Follett"};

        try (Connection con = Db.getConnection()) {

            // 1) Esquema: se puede repetir sin problema
            try (Statement st = con.createStatement()) {
                st.executeUpdate("""
                        CREATE TABLE IF NOT EXISTS autor (
                            id SERIAL PRIMARY KEY,
                            nombre VARCHAR(150) NOT NULL UNIQUE
                        )""");
                st.executeUpdate("""
                        ALTER TABLE libro
                        ADD COLUMN IF NOT EXISTS autor_id INTEGER REFERENCES autor(id)""");
            }

            // 2) Autores iniciales sin duplicar
            String sqlAutor = "INSERT INTO autor (nombre) VALUES (?) ON CONFLICT (nombre) DO NOTHING";
            try (PreparedStatement ps = con.prepareStatement(sqlAutor)) {
                for (String nombre : autores) {
                    ps.setString(1, nombre);
                    ps.executeUpdate();
                }
            }

            // 3) Relacionar libros por ISBN, sin suponer ids
            String sqlRel = "UPDATE libro SET autor_id = (SELECT id FROM autor WHERE nombre = ?) WHERE isbn = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlRel)) {
                for (String[] a : asignaciones) {
                    ps.setString(1, a[1]);
                    ps.setString(2, a[0]);
                    int filas = ps.executeUpdate();
                    if (filas == 0) {
                        System.out.println("AVISO: no se encontró ningún libro con ISBN " + a[0]);
                    } else {
                        System.out.println("ISBN " + a[0] + " -> " + filas + " fila(s) actualizada(s)");
                    }
                }
            }

            System.out.println("Preparación terminada.");

        } catch (SQLException e) {
            System.err.println("Error preparando la base de datos: " + e.getMessage());
        }
    }
}