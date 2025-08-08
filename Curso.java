import java.util.List;

public class Curso {
    private int idCurso;
    private String nombreCurso;
    private int numeroGrupo;
    private String descripcion;

    // Constructor de Curso
    public Curso(int idCurso, String nombreCurso, int numeroGrupo, String descripcion) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.numeroGrupo = numeroGrupo;
        this.descripcion = descripcion;
    }

    // Métodos getters y setters
    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getNumeroGrupo() {
        return numeroGrupo;
    }

    public void setNumeroGrupo(int numeroGrupo) {
        this.numeroGrupo = numeroGrupo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método para buscar un curso por su ID
    public static Curso buscarPorId(List<Curso> cursos, int id) {
        for (Curso curso : cursos) {
            if (curso.getIdCurso() == id) {
                return curso; // Retorna el curso si se encuentra en la lista
            }
        }
        return null;
    }

    // Método que devuelve una tipo cadena del objeto Curso --Bryan Aleman
    @Override
    public String toString() {
        return "Curso{" +
                "idCurso=" + idCurso +
                ", nombreCurso='" + nombreCurso + '\'' +
                ", numeroGrupo=" + numeroGrupo +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}