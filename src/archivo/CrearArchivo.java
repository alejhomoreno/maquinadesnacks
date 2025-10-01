package archivo;

import java.io.*;

public class CrearArchivo {

    public static void main(String[] args) {

        var nombreArchivo = "mi_archivo.txt";
        var archivo = new File(nombreArchivo);
        try {
            if (archivo.exists()) {
                System.out.println("El archivo ya existe!");

            } else {
                var salida = new PrintWriter(new FileWriter(archivo));
                salida.close();
                System.out.println("Se ha creado el arcivo");
            }
        } catch (IOException e) {
            System.out.println("Error al crear archivo" + e.getMessage());
            e.printStackTrace();
        }
    }
}
