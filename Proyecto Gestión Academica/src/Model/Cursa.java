package Model;

public class Cursa {
    
    private String dniAlumno;
    private int codigoAsignatura;
    
    public Cursa(String dniAlumno, int codigoAsignatura) {
        this.dniAlumno = dniAlumno;
        this.codigoAsignatura = codigoAsignatura;
    }

    public String getDniAlumno() {
        return dniAlumno;
    }

    public void setDniAlumno(String dniAlumno) {
        this.dniAlumno = dniAlumno;
    }

    public int getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(int codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    @Override
    public String toString() {
        return "Cursa [dniAlumno=" + dniAlumno + ", codigoAsignatura=" + codigoAsignatura + "]";
    }
}
