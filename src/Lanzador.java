import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Lanzador {

    public static void main(String[] args) {

    String rutaCarpeta = "C:\\Users\\Enrique\\Documents\\PGV\\multiprocess-java-app";

        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("La ruta especificada no existe o no es una carpeta: " + rutaCarpeta);
            return;
        }

        File[] ficheros = carpeta.listFiles((dir, name) -> name.startsWith("datos") && name.endsWith(".txt"));

        if (ficheros == null || ficheros.length == 0) {
            System.out.println("No se encontraron ficheros de entrada (datosX.txt) en " + rutaCarpeta);
            return;
        }
        
        List<Process> procesos = new ArrayList<>();

        for (File f : ficheros) {
            try {
                

                
                ProcessBuilder pb = new ProcessBuilder("java", "Hijo", f.getAbsolutePath());
                Process proceso = pb.start();
                procesos.add(proceso);
                System.out.println("Proceso iniciado para " + f);
                
            } catch (IOException e) {
                
                e.printStackTrace();
            }
        }

        for (Process proceso : procesos) {
            try {
                proceso.waitFor();
            } catch (InterruptedException e) {
                System.err.println("El proceso fue interrumpido: " + e.getMessage());
            }
        }
    }
}