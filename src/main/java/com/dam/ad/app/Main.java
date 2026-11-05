package com.dam.ad.app;

import com.dam.ad.dao.AutorDao;
import com.dam.ad.dao.LibroDao;

public class Main {

    public static void main(String[] args) {

        AutorDao autorDao = new AutorDao();
        LibroDao libroDao = new LibroDao();

        System.out.println("=== AUTORES ===");
        autorDao.findAll().forEach(System.out::println);

        System.out.println("\n=== LIBROS ===");
        libroDao.findAll().forEach(System.out::println);

        System.out.println("\n=== LIBROS DEL AUTOR 1 ===");
        libroDao.findByAutorId(1).forEach(System.out::println);

        System.out.println("\n=== LIBROS DEL AUTOR 999 (debe salir vacío) ===");
        System.out.println(libroDao.findByAutorId(999));
    }
}