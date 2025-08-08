import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private int idProfesor;
    private String nombreProfesor;
    private String primerApellido;
    private String segundoApellido;
    private List<Curso> cursos; // Lista de cursos que imparte el profesor

    // Constructor de Profesor
    public Profesor(int idProfesor, String nombreProfesor, String primerApellido, String segundoApellido) {
        this.idProfesor = idProfesor;
        this.nombreProfesor = nombreProfesor;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.cursos = new ArrayList<>(); // Inicialización de la lista de cursos
    }

    // Métodos getters y setters
    public int getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(int idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombreProfesor() {
        return nombreProfesor;
    }

    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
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

    // Método para buscar un profesor por su ID --Bryan Aleman
    public static Profesor buscarPorId(List<Profesor> profesores, int id) {
        for (Profesor profesor : profesores) {
            if (profesor.getIdProfesor() == id) {
                return profesor; // Retorna el profesor
            }
        }
        return null;
    }

    // Javier, Modificacion del toString y agregacion de una validacion junto al foreach
    @Override
    public String toString() {
        String resultado = "--- Profesor ---\n";
        resultado += "Profesor ID: " + idProfesor + "\n";
        resultado += "Nombre: " + nombreProfesor + "\n";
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