package maquinaSnacks;

import java.util.ArrayList;
import java.util.List;

public class Snacks {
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

    public static void agregarSnack(Snack snack) {
        snacks.add(snack);
    }

    public static void mostrarSnacks() {
        var inventarioSnacks = "";
        for (var snack : snacks) {
            inventarioSnacks += snack.toString() + "\n";
        }

        System.out.println("----- Snacks en el inventario -----");
        System.out.println(inventarioSnacks);
    }

    public static List<Snack> getSnacks(){
        return snacks;
    }
}
