package ejercicio1;

public class Empleado {
private String nombre;
private String mail;
private double telefono;
public Empleado(String nombre, String mail, double telefono) {
	super();
	this.nombre = nombre;
	this.mail = mail;
	this.telefono = telefono;
}
public String getNombre() {
	return nombre;
}
public String getMail() {
	return mail;
}
public double getTelefono() {
	return telefono;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public void setMail(String mail) {
	this.mail = mail;
}
public void setTelefono(double telefono) {
	this.telefono = telefono;
}






}