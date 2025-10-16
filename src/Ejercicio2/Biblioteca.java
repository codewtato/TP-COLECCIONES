package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }
    

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
            Libro nuevoLibro = new Libro(isbn, titulo, anioPublicacion, autor);
            libros.add(nuevoLibro);
    }

    public void listarLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) {
            if (l.getIsbn().equals(isbn)) {
                System.out.println("Libro encontrado! " + l);
                return l;
            }
        }
        System.out.println("NO SE ENCONTRO UN LIBRO CON ESE ISBN, INTENTA DENUEVO.");
        return null;
    }

    public void eliminarLibro(String isbn) {
        libros.removeIf(l -> l.getIsbn().equals(isbn));
    }

    public int obtenerCantidadLibros() {
        System.err.println("La cantidad de libros es " + libros.size());
        return libros.size();
    }

    public String getNombre() {
        return nombre;
    }


    public List<Libro> filtrarLibrosPorAnio(int anio) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : libros) {
            if (l.getAnioPublicacion() == anio) {
                resultado.add(l);
            }
        }
        System.out.println("Libro encontrado! " + resultado);
        return resultado;
    }

    public void mostrarAutoresDisponibles() {
        ArrayList<Autor> autoresUnicos = new ArrayList<>();

        for (Libro l : libros) {
            Autor autor = l.getAutor();
            if (!autoresUnicos.contains(autor)) {
                autoresUnicos.add(autor);
            }
        }
        System.out.println("Autores disponibles en la biblioteca: ");
        for (Autor autor : autoresUnicos) {
            System.out.println("- " + autor);
        }
    }
}
