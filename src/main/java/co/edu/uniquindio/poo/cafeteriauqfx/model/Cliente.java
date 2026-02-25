package co.edu.uniquindio.poo.cafeteriauqfx.model;

public class Cliente {
    private String nombre;
    private int edad;
    private String id;
    private String direccion;

    public Cliente(String nombre, int edad, String id, String direccion) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


}
