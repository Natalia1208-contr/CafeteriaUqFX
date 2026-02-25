package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.util.List;

public interface Consultable {
    public List<Pedido> buscarPorCLiente(Cliente cliente);
    public List<Vendible> obtenerMasVendidos(Cliente c,int min);
}
