package maquina_snacks_archivos.dominio;

import java.io.Serializable;
import java.util.Objects;

public class Snack implements Serializable {

    private static int contadorSnacks = 0;
    private int idSnacks;
    private String nombre;
    private double precio;

    public Snack() {
        this.idSnacks = ++Snack.contadorSnacks;
    }

    public Snack(String nombre, double precio) {
        this();
        this.nombre = nombre;
        this.precio = precio;
    }

    public Snack(String nombre, String precio) {
    }

    public static int getContadorSnacks() {
        return contadorSnacks;
    }

    public int getIdSnacks() {
        return idSnacks;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Snacks{" +
                "idSnacks=" + idSnacks +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
     public String escribirSnack(){
        return idSnacks + "," + nombre + "," + precio;
     }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Snack snacks = (Snack) o;
        return idSnacks == snacks.idSnacks && Double.compare(precio, snacks.precio) == 0 && Objects.equals(nombre, snacks.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSnacks, nombre, precio);
    }
}
