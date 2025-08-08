import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Queue;

public class AppUniversidad {
    public static void main(String[] args) throws IOException {
        seleccion();
    }

        static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        static List<Curso> cursosLista = new ArrayList<>();
        static List<Estudiante> estudiantesLista = new ArrayList<>();
        static List<Profesor> profesoresLista = new ArrayList<>();
        static PersonQueue estudiantesPorAtender = new PersonQueue();



    public static void mostrarMenu() {
            System.out.println("\nBienvenido a Cenfo-Universidad");
            System.out.println("\n--- CenfoUniversidad---");
            System.out.println("1. Crear curso");
            System.out.println("2. Crear estudiante");
            System.out.println("3. Asignar curso a estudiante");
            System.out.println("4. Crear profesor");
            System.out.println("5. Asignar curso a profesor");
            System.out.println("6. Buscar estudiante por ID");
            System.out.println("7. Buscar estudiante por nombre");
            System.out.println("8. Agregar estudiante a cola de cajas");
            System.out.println("9. Atender a la Siguiente Persona");
            System.out.println("10. Imprimir Arreglos");
            System.out.println("11. Salir");
            System.out.print("Por favor seleccione una opcion!:");
        }

    public static void seleccion() throws IOException {

        int opcion = -1;
        do {
            mostrarMenu();
            opcion = Integer.parseInt(reader.readLine());
            procesarOpcion(opcion);
        } while (opcion != 0);

    }

    public static void procesarOpcion(int opcion) {
        try {
            switch (opcion) {
                case 1:
                    crearCurso();
                    break;
                case 2:
                    crearEstudiante();
                    break;
                case 3:
                    asignarCursoEstudiante();
                    break;
                case 4:
                    crearProfesor();
                    break;
                case 5:
                    asignarCursoProfesor();
                    break;
                case 6:
                    buscarEstudiantePorId();
                    break;
                case 7:
                    buscarEstudiantePorNombre();
                    break;
                case 8:
                    agregarEstudianteColaCajas();
                    break;
                case 9:
                    atenderSiguientePersona();
                    break;
                case 10:
                    imprimirArreglos();
                    break;
                case 11:
                    System.out.println("Saliendo del programa...");
                    return;
                default:
                    System.out.println("Opción no válida. Por favor, ingrese un número válido.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    private static void crearCurso() {
        try {
            System.out.print("Ingrese el id del curso: ");
            int idCurso = Integer.parseInt(reader.readLine());
            System.out.print("Ingrese el nombre del curso: ");
            String nombreCurso = reader.readLine();
            System.out.print("Ingrese el número del grupo: ");
            int numeroGrupo = Integer.parseInt(reader.readLine());
            System.out.print("Ingrese la descripción del curso: ");
            String descripcion = reader.readLine();
            Curso nuevoCurso = new Curso(idCurso, nombreCurso, numeroGrupo, descripcion);
            cursosLista.add(nuevoCurso);
            System.out.println("¡Curso creado exitosamente!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void crearEstudiante() {
        try {
            System.out.print("Ingrese el id del estudiante: ");
            int idEstudiante = Integer.parseInt(reader.readLine());
            System.out.print("Ingrese el nombre del estudiante: ");
            String nombreEstudiante = reader.readLine();
            System.out.print("Ingrese el primer apellido del estudiante: ");
            String primerApellido = reader.readLine();
            System.out.print("Ingrese el segundo apellido del estudiante: ");
            String segundoApellido = reader.readLine();
            Estudiante nuevoEstudiante = new Estudiante(idEstudiante, nombreEstudiante, primerApellido, segundoApellido);
            estudiantesLista.add(nuevoEstudiante);
            System.out.println("¡Estudiante creado exitosamente!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void asignarCursoEstudiante() {
        try {
            System.out.print("Ingrese el ID del estudiante: ");
            int idEstudianteAsignar = Integer.parseInt(reader.readLine());
            Estudiante estudianteAsignar = Estudiante.buscarPorId(estudiantesLista, idEstudianteAsignar);
            if (estudianteAsignar != null) {
                System.out.print("Ingrese el ID del curso a asignar: ");
                int idCursoAsignar = Integer.parseInt(reader.readLine());
                Curso cursoAsignar = Curso.buscarPorId(cursosLista, idCursoAsignar);
                if (cursoAsignar != null) {
                    if (!estudianteAsignar.getCursos().contains(cursoAsignar)) {
                        estudianteAsignar.getCursos().add(cursoAsignar);
                        System.out.println("¡Curso asignado correctamente!");
                    } else {
                        System.out.println("El estudiante ya está inscrito en este curso.");
                    }
                } else {
                    System.out.println("El curso no existe.");
                }
            } else {
                System.out.println("El estudiante no existe.");
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void crearProfesor() {
        try {
            System.out.print("Ingrese el id del profesor: ");
            int idProfesor = Integer.parseInt(reader.readLine());
            System.out.print("Ingrese el nombre del profesor: ");
            String nombreProfesor = reader.readLine();
            System.out.print("Ingrese el primer apellido del profesor: ");
            String primerApellidoProfesor = reader.readLine();
            System.out.print("Ingrese el segundo apellido del profesor: ");
            String segundoApellidoProfesor = reader.readLine();
            Profesor nuevoProfesor = new Profesor(idProfesor, nombreProfesor, primerApellidoProfesor, segundoApellidoProfesor);
            profesoresLista.add(nuevoProfesor);
            System.out.println("¡Profesor creado exitosamente!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void asignarCursoProfesor() {
        try {
            System.out.print("Ingrese el ID del profesor a asignar el curso: ");
            int idProfesorAsignar = Integer.parseInt(reader.readLine());
            Profesor profesorAsignar = Profesor.buscarPorId(profesoresLista, idProfesorAsignar);
            if (profesorAsignar != null) {
                System.out.print("Ingrese el ID del curso a asignar al profesor: ");
                int idCursoProfesor = Integer.parseInt(reader.readLine());
                Curso cursoProfesor = Curso.buscarPorId(cursosLista, idCursoProfesor);
                if (cursoProfesor != null) {
                    if (!profesorAsignar.getCursos().contains(cursoProfesor)) {
                        profesorAsignar.getCursos().add(cursoProfesor);
                        System.out.println("¡Curso asignado correctamente al profesor!");
                    } else {
                        System.out.println("El curso ya está asignado a este profesor.");
                    }
                } else {
                    System.out.println("El curso no existe.");
                }
            } else {
                System.out.println("El profesor no existe.");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void buscarEstudiantePorId() {
        try {
            System.out.print("Ingrese el ID del estudiante a buscar: ");
            int idBuscarEstudiante = Integer.parseInt(reader.readLine());
            Estudiante estudianteEncontrado = Estudiante.buscarPorId(estudiantesLista, idBuscarEstudiante);
            if (estudianteEncontrado != null) {
                System.out.println("Estudiante encontrado: \n" + estudianteEncontrado);
            } else {
                System.out.println("Estudiante no encontrado.");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void buscarEstudiantePorNombre() {
        try {
            System.out.print("Ingrese el nombre del estudiante a buscar: ");
            String nombreBuscar = reader.readLine();
            List<Estudiante> estudiantesEncontrados = Estudiante.buscarPorNombre(estudiantesLista, nombreBuscar);
            if (!estudiantesEncontrados.isEmpty()) {
                System.out.println("Estudiantes encontrados: ");
                for (Estudiante est : estudiantesEncontrados) {
                    System.out.println(est);
                }
            } else {
                System.out.println("No se encontraron estudiantes con ese nombre.");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void agregarEstudianteColaCajas() {
            try {
                System.out.print("Ingrese el ID del estudiante que se desea agregar a la cola: ");
                int estAtender = Integer.parseInt(reader.readLine());
                estudiantesPorAtender.enqueue(estAtender);
                int idBuscarEstudianteCajas = estAtender;
                Estudiante estudianteEncontradoCajas = Estudiante.buscarPorId(estudiantesLista, idBuscarEstudianteCajas);
                System.out.println("Estudiante agregado a la cola. Sus datos son: \n" + estudianteEncontradoCajas);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
    }


    private static void atenderSiguientePersona() {
           if (!estudiantesPorAtender.isEmpty()){
               PersonNode person = estudiantesPorAtender.dequeue();
               Estudiante estuianteAtendido = Estudiante.buscarPorId(estudiantesLista, person.getData());

               System.out.println("Las siguiente persona en ser antendida es: \n"+estuianteAtendido);
           }else {
               System.out.println("No hay mas personas en la cola por atender!");
           }
    }

    private static void imprimirArreglos(){
        try {

            for (Curso curso : cursosLista) {
                System.out.println(curso.toString());
            }

            for (Estudiante est : estudiantesLista) {
                System.out.println(est.toString());
            }

            for (Profesor prof : profesoresLista) {
                System.out.println(prof.toString());
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}