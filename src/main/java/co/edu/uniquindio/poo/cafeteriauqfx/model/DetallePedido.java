package co.edu.uniquindio.poo.cafeteriauqfx.model;

public class DetallePedido {
    private Vendible producto;
    private int cantidad;
    private double subTotal;

    public DetallePedido(Vendible producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.subTotal = calcularSubTotal();
    }

    public Vendible getProducto() {
        return producto;
    }

    public void setProducto(Vendible producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public double  calcularSubTotal() {
        return producto.getPrecio() * cantidad;
    }
}
