import java.util.*;

public class Main {
    public static void main(String[] args) {
        //tp2
        List<Alumno> listaAlumnos = new ArrayList<>();

        listaAlumnos.add(new Alumno("Carlos", 8.5));
        listaAlumnos.add(new Alumno("Maria", 9.0));
        listaAlumnos.add(new Alumno("Pedro", 7.8));
        listaAlumnos.add(new Alumno("Maria", 9.0));

        System.out.println("Lista de estudiantes:");
        System.out.println("--------------------");

        for (Alumno alumno : listaAlumnos) {
            System.out.println(alumno);
        }

        //tp3
        Set<Producto> catalogo = new HashSet<>();

        catalogo.add(new Producto("P101", "Laptop"));
        catalogo.add(new Producto("P102", "Mouse"));
        catalogo.add(new Producto("P103", "Teclado"));
        catalogo.add(new Producto("P101", "Laptop Gaming"));

        System.out.println("Catálogo de productos (HashSet):");
        System.out.println("-----------------------------------");

        for (Producto producto : catalogo) {
            System.out.println(producto);
        }

        //tp4
        Map<String, Curso> mapaCursos = new HashMap<>();

        mapaCursos.put("C101", new Curso("Programación I", "Juan Pérez"));
        mapaCursos.put("C102", new Curso("Bases de Datos", "Ana Gómez"));
        mapaCursos.put("C103", new Curso("Sistemas Operativos", "Luis Fernández"));

        System.out.println("Cursos en el sistema:");
        System.out.println("-------------------------");

        String codigoBuscado = "C102";
        Curso cursoEncontrado = mapaCursos.get(codigoBuscado);
        if (cursoEncontrado != null) {
            System.out.println("Curso encontrado con el código " + codigoBuscado + ": " + cursoEncontrado);
        }

        System.out.println("\nRecorriendo todas las entradas del mapa:");
        System.out.println("----------------------------------------");

        for (Map.Entry<String, Curso> entry : mapaCursos.entrySet()) {
            String codigo = entry.getKey();
            Curso curso = entry.getValue();
            System.out.println("Código: " + codigo + ", " + curso);
        }

    }
}