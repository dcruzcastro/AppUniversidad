import java.util.List;
import java.util.ArrayList;

public class Estudiante {
    // Atributos de la clase Estudiante
    private int idEstudiante;
    private String nombreEstudiante;
    private String primerApellido;
    private String segundoApellido;
    private List<Curso> cursos; // Se crea lista de cursos

    // Constructor de Estudiante
    public Estudiante(int idEstudiante, String nombreEstudiante, String primerApellido, String segundoApellido) {
        this.idEstudiante = idEstudiante;
        this.nombreEstudiante = nombreEstudiante;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.cursos = new ArrayList<>(); // Inicialización de la lista de cursos
    }

    // Métodos getters y setters
    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

    // Método para buscar un estudiante por su ID
    //(Lo implemente por error, no lei el docuemnto bien)
    public static Estudiante buscarPorId(List<Estudiante> estudiantes, int id) {
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getIdEstudiante() == id) {
                return estudiante;
            }
        }
        return null; // Retorna null si el estudiante no se encuentra en la lista
    }

    // Método para buscar estudiantes por su nombre --Bryan Aleman
    //(Lo implemente por error, no lei el docuemnto bien)
    public static List<Estudiante> buscarPorNombre(List<Estudiante> estudiantes, String nombre) {
        List<Estudiante> estudiantesEncontrados = new ArrayList<>();
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getNombreEstudiante().equalsIgnoreCase(nombre)) {
                estudiantesEncontrados.add(estudiante);
            }
        }
        return estudiantesEncontrados; // Retorna la lista de estudiantes encontrados con el nombre
    }

    // Javier, Modificacion del toString y agregacion de una validacion junto al foreach
    @Override
    public String toString() {
        String resultado = "--- Estudiante ---\n";
        resultado += "Id: " + idEstudiante + "\n";
        resultado += "Nombre: " + nombreEstudiante + "\n";
        resultado += "PrimerApellido: " + primerApellido + "\n";
        resultado += "SegundoApellido: " + segundoApellido + "\n";

        if (!cursos.isEmpty()) {
            resultado += "--- Cursos Asociadas ---\n";
            for (Curso cursoTemp : cursos) {
                resultado += cursoTemp.toString() + "\n";
            }
        }
        return resultado;
    }
}