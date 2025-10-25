package utn.tp7.ej2;

public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();

    public void mostrarArea() {
        System.out.println(nombre + " - Área: " + calcularArea());
    }
}
