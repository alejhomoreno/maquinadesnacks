package maquina_snacks_archivos.presentacion;

import maquina_snacks_archivos.servicio.IServivioSnacks;
import maquina_snacks_archivos.servicio.ServicioSnackLista;
import maquina_snacks_archivos.dominio.Snack;
import maquina_snacks_archivos.servicio.ServicioSnacksArchivos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {
    public static void main(String[] args) {
        maquinaSnacks();
    }

    public static void maquinaSnacks() {
        var salir = false;
        var consola = new Scanner(System.in);
//        IServivioSnacks servicioSnacks = new ServicioSnackLista();
        IServivioSnacks servicioSnacks = new ServicioSnacksArchivos();
        List<Snack> productos = new ArrayList<>();
        System.out.println("*** Maquina de Snacks ***");
        servicioSnacks.mostrarSnacks();
        while (!salir) {
            try {
                var opcion = mostrarMenu(consola);
                salir = ejecutarOpciones(opcion, consola, productos, servicioSnacks);

            } catch (Exception e) {
                System.out.println("Ocurrio un error: " + e.getMessage());
            } finally {
                System.out.println();
            }
        }
    }

    private static int mostrarMenu(Scanner consola) {
        System.out.print("""
                Menu:
                1. Comprar Snack
                2. Mostrar Ticket
                3. Agregar Nuevos Snack
                4. Salir
                Elige una opcion:\s""");
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos, IServivioSnacks servivioSnacks) {

        var salir = false;
        switch (opcion) {
            case 1 -> comprarSnack(consola, productos, servivioSnacks);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola, servivioSnacks);
            case 4 -> {
                System.out.println("Regresa pronto!");
                salir = true;
            }
            default -> System.out.println("Opcion invalidad: " + opcion);
        }
        return salir;
    }

    private static void comprarSnack(Scanner consola, List<Snack> productos, IServivioSnacks servivioSnacks) {
        System.out.print("Que snack quieres comprar (id)? ");
        var idSnack = Integer.parseInt(consola.nextLine());
        var snackEncontrado = false;
        for (var snack : servivioSnacks.getSnacks()) {
            if (idSnack == snack.getIdSnacks()) {
                productos.add(snack);
                System.out.println("Ok, Snack agregado: " + snack);
                snackEncontrado = true;
                break;
            }
        }
        if (!snackEncontrado) {
            System.out.println("id de snack no encontrado: " + idSnack);

        }
    }

    private static void mostrarTicket(List<Snack> productos) {
        StringBuilder ticket = new StringBuilder("*** Ticked de venta ***");
        var total = 0.0;
        for (var producto : productos) {
            ticket.append("\n\t- ").append(producto.getNombre()).append(" - $").append(producto.getPrecio());
            total += producto.getPrecio();
        }
        ticket.append("\n\tTotal -> $").append(total);
        System.out.println(ticket);
    }

    private static void agregarSnack(Scanner consola, IServivioSnacks servivioSnacks) {
        System.out.println("Nombre del snack: ");
        var nombre = consola.nextLine();
        System.out.println("Precio del snack: ");
        var precio = Double.parseDouble(consola.nextLine());
        servivioSnacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("Tu snack se ha agregado correctamente");
        servivioSnacks.mostrarSnacks();
    }
}
