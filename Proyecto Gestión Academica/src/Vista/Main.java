package Vista;

import helpers.Lector;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("========================");
        System.out.println("SISTEMA DE GESTIÓN ACADÉMICA");
        System.out.println("========================");
        
        boolean salir = false;
        
        while (!salir) {
            System.out.println("\n========== MENÚ PRINCIPAL ==========");
            System.out.println("1. Gestión");
            System.out.println("2. Consultas");
            System.out.println("3. Salir");
            
            int opcion = Lector.pedirOpcion("Seleccione una opción: ");
            
            switch (opcion) {
                case 1:
                    MenuGestion menuGestion = new MenuGestion();
                    menuGestion.mostrarMenu();
                    break;
                case 2:
                    MenuConsultas menuConsultas = new MenuConsultas();
                    menuConsultas.mostrarMenu();
                    break;
                case 3:
                    System.out.println("\nGracias por usar el Sistema de Gestión Académica.");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        
        Lector.cierraLector();
    }
}
