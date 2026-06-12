package ejercicio1;

public class Producto {
	private double precio;
	private double codigo;
	private String descripcion;
	public Producto(double precio, double codigo, String descripcion) {
		super();
		this.precio = precio;
		this.codigo = codigo;
		this.descripcion = descripcion;
	}
	public double getPrecio() {
		return precio;
	}
	
	public double getCodigo() {
		return codigo;
	}
	
	public String getDescripcion() {
		return descripcion;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public void setCodigo(double codigo) {
		this.codigo = codigo;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
