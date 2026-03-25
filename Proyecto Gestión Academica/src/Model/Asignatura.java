package Model;

public class Asignatura {

    private String nombre;
    private Profesor profesor;
    private int codigo_asignatura;

    public Asignatura(String nombre, Profesor profesor, int codigo_asignatura) {
        this.nombre = nombre;
        this.profesor = profesor;
        this.codigo_asignatura = codigo_asignatura;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Profesor profesor() {
        return profesor;
    }

    public Profesor getProfesor() {
        return profesor;
    }
    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }
    public int getCodigo_asignatura() {
        return codigo_asignatura;
    }
    public void setCodigo_asignatura(int codigo_asignatura) {
        this.codigo_asignatura = codigo_asignatura;
    }
    @Override
    public String toString() {
        return "Asignatura [nombre=" + nombre + ", profesor=" + profesor + ", codigo_asignatura=" + codigo_asignatura + "]";
    }
    
    

    
}
