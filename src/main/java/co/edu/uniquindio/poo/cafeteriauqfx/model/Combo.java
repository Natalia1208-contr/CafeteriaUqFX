package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.util.List;

public class Combo implements Vendible {
    private String nombre;
    private String codigo;
    private List<Producto> productos;
    private double descuento;

    public Combo(String nombre, List<Producto> productos, double descuento) {
        this.nombre = nombre;
        this.productos = productos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double getPrecio(){
        double suma= productos.stream().mapToDouble(Producto::getPrecio).sum();
        return suma*(1-descuento);
    }
}
