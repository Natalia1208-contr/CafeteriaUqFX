package co.edu.uniquindio.poo.cafeteriauqfx;

import co.edu.uniquindio.poo.cafeteriauqfx.model.*;

import java.util.ArrayList;
import java.util.List;

public class Registros {
    public boolean buscarCliente(Cafeteria cafeteria,String id) {
        List<Cliente> clientes = cafeteria.getClientes();
        for (Cliente c : clientes) {
            if (c.getId().equals(id)) {
                return true;
            }
        }return false;
    }
    public void registrarCliente(Cafeteria cafeteria,Cliente cliente) {
        if(!buscarCliente(cafeteria,cliente.getId())){
            cafeteria.getClientes().add(cliente);
        }else {
            System.out.println("El cliente ya existe");
        }
    }

    public boolean buscarProducto(Cafeteria cafeteria,String codigo){
        List<Vendible> productos=cafeteria.getProductos();
        for(Vendible p:productos){
            if(p.getCodigo().equals(codigo)){
                return true;
            }
        }return false;
    }
    public void registrarProducto(Cafeteria cafeteria,Producto producto) {
        if(!buscarProducto(cafeteria,producto.getCodigo())){
            cafeteria.getProductos().add(producto);
        }else {
            System.out.println("El producto ya existe");
        }
    }
}
