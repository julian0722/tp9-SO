package ejercicio1;

public class Prueba {

    public static void main(String[] args) {

        Empleado e1 = new Empleado("Julian", "julian@gmail.com", 223454367);

        Producto p1 = new Producto(1200, 0031, "fiedos");
        Producto p2 = new Producto(900, 0022, "arroz");

        LineaDePedido l1 = new LineaDePedido(p1, 2);
        LineaDePedido l2 = new LineaDePedido(p2, 3);

        Pedido pedido = new Pedido(e1, 11.06);

        pedido.getLineas().add(l1);
        pedido.getLineas().add(l2);
        System.out.println("Empleado: " + e1.getNombre());
        System.out.println("Fecha: " + pedido.getFecha());
        System.out.println("Cantidad de lineas: " + pedido.getLineas().size());
    }
}
