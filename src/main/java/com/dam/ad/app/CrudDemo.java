package com.dam.ad.app;

import com.dam.ad.dao.AutorDao;
import com.dam.ad.dao.LibroDao;
import com.dam.ad.model.Autor;
import com.dam.ad.model.Libro;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CrudDemo {

    private static final LibroDao libroDao = new LibroDao();
    private static final AutorDao autorDao = new AutorDao();

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int opcion;

            do {
                mostrarMenu();
                opcion = leerEntero(sc, "Elige una opción: ");

                try {
                    switch (opcion) {
                        case 1 -> listarLibros();
                        case 2 -> anadirLibro(sc);
                        case 3 -> cambiarDisponibilidad(sc);
                        case 4 -> borrarLibro(sc);
                        case 5 -> consultarPorAutor(sc);
                        case 0 -> System.out.println("Saliendo...");
                        default -> System.out.println("Opción no válida.");
                    }
                } catch (RuntimeException e) {
                    // Errores de BD (ISBN duplicado, etc.): se muestran y el menú sigue
                    System.out.println("ERROR: " + e.getMessage()
                            + (e.getCause() != null ? " -> " + e.getCause().getMessage() : ""));
                }

            } while (opcion != 0);
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== BIBLIOTECA ===");
        System.out.println("1) Listar libros");
        System.out.println("2) Añadir libro");
        System.out.println("3) Cambiar disponibilidad");
        System.out.println("4) Borrar libro");
        System.out.println("5) Consultar libros por autor");
        System.out.println("0) Salir");
    }

    private static void listarLibros() {
        List<Libro> libros = libroDao.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private static void anadirLibro(Scanner sc) {
        System.out.print("Título: ");
        String titulo = sc.nextLine().trim();

        System.out.print("ISBN: ");
        String isbn = sc.nextLine().trim();

        int anio = leerEntero(sc, "Año: ");

        mostrarAutores();
        int autorId = leerEntero(sc, "Id del autor: ");

        if (autorDao.findById(autorId).isEmpty()) {
            System.out.println("No existe ningún autor con id=" + autorId + ". Libro no añadido.");
            return;
        }

        Libro nuevo = new Libro(titulo, isbn, anio, true, autorId);
        int id = libroDao.insert(nuevo);
        System.out.println("Libro añadido con id=" + id);
    }

    private static void cambiarDisponibilidad(Scanner sc) {
        int id = leerEntero(sc, "Id del libro: ");

        Optional<Libro> opt = libroDao.findById(id);
        if (opt.isEmpty()) {
            System.out.println("No existe ningún libro con id=" + id);
            return;
        }

        Libro libro = opt.get();
        libro.setDisponible(!libro.isDisponible());

        boolean actualizado = libroDao.update(libro);
        System.out.println(actualizado
                ? "Disponibilidad cambiada a " + libro.isDisponible()
                : "No se actualizó ninguna fila.");
    }

    private static void borrarLibro(Scanner sc) {
        int id = leerEntero(sc, "Id del libro a borrar: ");

        boolean borrado = libroDao.deleteById(id);
        System.out.println(borrado
                ? "Libro id=" + id + " borrado."
                : "No existe ningún libro con id=" + id);
    }

    private static void consultarPorAutor(Scanner sc) {
        mostrarAutores();
        int autorId = leerEntero(sc, "Id del autor: ");

        List<Libro> libros = libroDao.findByAutorId(autorId);
        if (libros.isEmpty()) {
            System.out.println("Ese autor no tiene libros (o no existe).");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private static void mostrarAutores() {
        System.out.println("Autores:");
        for (Autor a : autorDao.findAll()) {
            System.out.println("  " + a.getId() + ") " + a.getNombre());
        }
    }

    // Lee un entero sin que el programa explote si escribes letras
    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número. Inténtalo otra vez.");
            }
        }
    }
}