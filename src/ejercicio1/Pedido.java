package ejercicio1;

import java.util.ArrayList;

public class Pedido {
    private Empleado empleado;
    private double fecha;
    private ArrayList<LineaDePedido> lineas;

    public Pedido(Empleado empleado, double fecha) {
        this.empleado = empleado;
        this.fecha = fecha;
        this.lineas = new ArrayList<>();
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public double getFecha() {
        return fecha;
    }

    public ArrayList<LineaDePedido> getLineas() {
        return lineas;
    }
}
