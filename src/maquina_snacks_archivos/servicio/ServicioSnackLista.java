package maquina_snacks_archivos.servicio;

import maquina_snacks_archivos.dominio.Snack;

import java.util.ArrayList;
import java.util.List;

public class ServicioSnackLista implements IServivioSnacks{
    private static final List<Snack> snacks;

    static {
        snacks = new ArrayList<>();
        snacks.add(new Snack("papas", 2));
        snacks.add(new Snack("coca cola", 1.5));
        snacks.add(new Snack("Barra de Chocolate", 1.25));
        snacks.add(new Snack("Galletas", 1.75));
        snacks.add(new Snack("Agua", 1.00));
        snacks.add(new Snack("Jugo de Naranja", 2.50));
        snacks.add(new Snack("Chicle", 0.50));
    }

    public  void agregarSnack(Snack snack) {
        snacks.add(snack);
    }

    public  void mostrarSnacks() {
        var inventarioSnacks = "";
        for (var snack : snacks) {
            inventarioSnacks += snack.toString() + "\n";
        }

        System.out.println("----- Snacks en el inventario -----");
        System.out.println(inventarioSnacks);
    }

    public List<Snack> getSnacks(){
        return snacks;
    }
}
