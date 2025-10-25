package utn.tp7;

import utn.tp7.ej1.*;
import utn.tp7.ej2.*;
import utn.tp7.ej3.*;
import utn.tp7.ej4.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== PUNTO 1: VEHÍCULOS =====");
        Auto auto = new Auto("Toyota", "Corolla", 4);
        auto.mostrarInfo();

        System.out.println("\n===== PUNTO 2: FIGURAS =====");
        Figura[] figuras = { new Circulo(5), new Rectangulo(4, 6) };
        for (Figura f : figuras) f.mostrarArea();

        System.out.println("\n===== PUNTO 3: EMPLEADOS =====");
        Empleado[] empleados = {
                new EmpleadoPlanta("Ana", 2000, 500),
                new EmpleadoTemporal("Juan", 20, 80)
        };

        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " cobra: $" + e.calcularSueldo());
            if (e instanceof EmpleadoPlanta)
                System.out.println(" -> Es empleado de planta.");
            else if (e instanceof EmpleadoTemporal)
                System.out.println(" -> Es empleado temporal.");
        }

        System.out.println("\n===== PUNTO 4: ANIMALES =====");
        Animal[] animales = {
                new Perro("Firulais"),
                new Gato("Michi"),
                new Vaca("Lola")
        };

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido();
        }
    }
}