package Ejercicio2;

public class Principal {
    public static void main(String[] args) {
// -1
        Biblioteca avellaneda = new Biblioteca();
// -2
        Autor leomessi = new Autor("10", "Leo Messi", "Argentina");
        Autor alexis = new Autor("08", "Alexis Sanchez", "Chile");
        Autor paolo = new Autor("09", "Paolo Guerrero", "Peru");
// -3
        avellaneda.agregarLibro("089533", "Lo logré", 2022, leomessi);
        avellaneda.agregarLibro("646777", "La leyenda de Peru", 2019, paolo);
        avellaneda.agregarLibro("5345345353", "La era dorada", 2018, alexis);
        avellaneda.agregarLibro("648884", "CR7: El fracaso", 2024, leomessi);
        avellaneda.agregarLibro("62889693", "El mas ganador", 2032, leomessi);
// -4
        System.out.println("*-------------------*");
        avellaneda.listarLibros();
        System.out.println("*-------------------*");
// -5
        avellaneda.buscarLibroPorIsbn("000");
        avellaneda.buscarLibroPorIsbn("648884");
        System.out.println("*-------------------*");
// -6
        avellaneda.filtrarLibrosPorAnio(2022);
        System.out.println("*-------------------*");
        avellaneda.listarLibros();
        System.out.println("*-------------------*");
// -7
        avellaneda.eliminarLibro("5345345353");
        avellaneda.listarLibros();
        System.out.println("*-------------------*");
// -8
        avellaneda.obtenerCantidadLibros();
        System.out.println("*-------------------*");
// -9
        avellaneda.mostrarAutoresDisponibles();
        System.out.println("*-------------------*");
    }


}
