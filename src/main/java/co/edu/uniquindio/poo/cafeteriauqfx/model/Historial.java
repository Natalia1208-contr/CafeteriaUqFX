package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Historial implements Consultable{
    private Cafeteria cafeteria;
    private List<Pedido> pedidos;

    public Historial(Cafeteria cafeteria) {
        this.cafeteria = cafeteria;
        List<Pedido> pedidos = cafeteria.getPedidos();
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public Cafeteria getCafeteria() {
        return cafeteria;
    }

    public void setCafeteria(Cafeteria cafeteria) {
        this.cafeteria = cafeteria;
    }

    public void guardarPedido(Pedido pedido) {
         for (Pedido p : pedidos) {
             if(p!=pedido){
                 pedidos.add(p);
             }
         }
    }

    @Override
    public List<Pedido> buscarPorCLiente(Cliente cliente) {
        List<Pedido> pedidos = cafeteria.getPedidos();
        for (Pedido pedido : pedidos) {
            if (pedido.getCliente().equals(cliente)) {
                pedidos.add(pedido);
            }
        }
        return pedidos;
    }

    @Override
    public List<Vendible> obtenerMasVendidos(Cliente cliente,int cantidadMin) {
        return pedidos;
    }
}
