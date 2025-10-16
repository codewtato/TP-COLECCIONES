package Ejercicio3;

public class Principal {
    public static void main(String[] args) {
        Universidad univ = new Universidad("UNIVERSIDAD UTN(TUPAD) A DISTANCIA");

// 1.
        Profesor p1 = new Profesor("P01", "Maxi Programa", "Matemática");
        Profesor p2 = new Profesor("P02", "Charly Cimino", "Programación");
        Profesor p3 = new Profesor("P03", "Lautaro Martinez", "Bases de Datos");

// 2.
        Curso c1 = new Curso("C101", "Álgebra ");
        Curso c2 = new Curso("C102", "Programacion I ");
        Curso c3 = new Curso("C103", "Programación II ");
        Curso c4 = new Curso("C104", "Base de Datos ");
        Curso c5 = new Curso("C105", "Probabilidad y Estadística ");

// 3.
        univ.agregarProfesor(p1);
        univ.agregarProfesor(p2);
        univ.agregarProfesor(p3);

        univ.agregarCurso(c1);
        univ.agregarCurso(c2);
        univ.agregarCurso(c3);
        univ.agregarCurso(c4);
        univ.agregarCurso(c5);
        

// 4.
        univ.asignarProfesorACurso("C101", "P01");
        univ.asignarProfesorACurso("C102", "P02");
        univ.asignarProfesorACurso("C103", "P02");
        univ.asignarProfesorACurso("C104", "P03");
        System.out.println("*-------------------*");
// 5.
        System.out.println("\nCursos:");
        univ.listarCursos();

        System.out.println("\nProfesores:");
        univ.listarProfesores();

//
        System.out.println("\nCambio de profesor:");
        univ.asignarProfesorACurso("C104", "P02");

        univ.listarCursos();
        univ.listarProfesores();
        System.out.println("*-------------------*");

// 7 Eliminar un curso
        System.out.println("\nEliminando curso C103:");
        univ.eliminarCurso("C103");
        univ.listarProfesores();
        System.out.println("*-------------------*");

// 8 Eliminar un profesor
        System.out.println("\nEliminando profesor P01:");
        univ.eliminarProfesor("P01");
        univ.listarCursos();
        System.out.println("*-------------------*");

// 9
        System.out.println("\nReporte de cursos por profesor:");
        univ.reporteCantidadCursosPorProfesor();
        System.out.println("*-------------------*");
    }
}

