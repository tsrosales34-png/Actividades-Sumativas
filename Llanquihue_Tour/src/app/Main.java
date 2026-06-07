package app;
import model.*;
public class Main {
    public static void main(String[] args) {
        // 1.- crear los objetos
        Direccion dir1 = new Direccion("Costanera 450", "Puerto Varas", "Los Lagos");
        Direccion dir2 = new Direccion("O Higgins 123", "Llanquihue", "Los Lagos" );

        //2.- las tres instancias de objetos

        Persona cliente = new Persona("12345678-9", "Fernanda Lopes", dir1);
        Empleado guia = new Empleado("98765432-1", "Juan Perez",dir2,"Guia de Montaña");
        Empleado administrativo = new Empleado("11222333-4", "Ana Maria", dir1, "Secretaria" );

        // Mostrar Resultados por consola con toString()

        System.out.println("---DATOS DEL SISTEMA DE LLANQUIHUE TOUR---");
        System.out.println(cliente.toString());
        System.out.println(guia.toString());
        System.out.println(administrativo.toString());



    }
}
