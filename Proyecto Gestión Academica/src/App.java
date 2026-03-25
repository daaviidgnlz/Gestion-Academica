import java.util.ArrayList;

import AccesoDatos.AsigRepository;
import AccesoDatos.ConnectionDB;
import AccesoDatos.ProfeRepository;
import Model.*;
import Vista.Main;

public class App {
    public static void main(String[] args) throws Exception {
        ConnectionDB.getConnection();
        Main.main(args);
        /*Asignatura a = AsigRepository.findByCodigo(1);

        System.out.println(a.getProfesor().getNombre());  

        Profesor p = ProfeRepository.findByDni("99999999R");
        a.setProfesor(p);
        AsigRepository.update(a);

        System.out.println(a.getProfesor().getNombre());

        Profesor p = ProfeRepository.findByDni("21036651S'; DELETE FROM PROFESOR WHERE '1'='1");
        ArrayList<Asignatura> asignaturas = AsigRepository.findByProfesorDni(p);
        for(Asignatura a : asignaturas){
            System.out.println(a);
        }*/



    }
}
