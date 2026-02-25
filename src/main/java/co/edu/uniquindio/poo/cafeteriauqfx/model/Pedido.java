package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String codigo;
    private Cliente cliente;
    private List<DetallePedido> detalles;
    private LocalDate fecha;

    public Pedido(String codigo, Cliente cliente, List<Producto> productos) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
        this.fecha = LocalDate.now();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> productos) {
        this.detalles = productos;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double calcularTotalPedido(double descuento, double impuesto){
        double total = 0;
        for(DetallePedido detalle: detalles){
            total+= detalle.calcularSubTotal();
        }
        total-=total*(1-descuento);
        total+=total*impuesto;
        return total;
    }
}
