package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.util.ArrayList;
import java.util.List;

public class Cafeteria {
    private String nit;
    private String nombre;
    private List<Pedido> pedidos;
    private List<Cliente> clientes;
    private List<Vendible> productos;

    public Cafeteria(String nit, String nombre) {
        this.nit = nit;
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.productos = new ArrayList<>();
    }
    public String getNit() {return nit;}
    public void setNit(String nit) {this.nit = nit;}
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public List<Vendible> getProductos() {
        return productos;
    }

    public void setProductos(List<Vendible> productos) {
        this.productos = productos;
    }
}
