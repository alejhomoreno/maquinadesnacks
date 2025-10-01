package archivo;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class LeerTodo {
    public static void main(String[] args) {
        var nombreArchivo = "mi_archivo.txt";
        try {
            List<String> lineas = Files.readAllLines(Paths.get(nombreArchivo));
            System.out.println("contenido del archivo: ");
            for (String linea: lineas){
                System.out.println(linea);
            }
        }catch (Exception e){
            System.out.println("Error al leer el archivo");
            e.printStackTrace();
        }
    }
}
