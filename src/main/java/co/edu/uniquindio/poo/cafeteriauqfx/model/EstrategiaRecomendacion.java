package co.edu.uniquindio.poo.cafeteriauqfx.model;

import java.util.List;

public interface EstrategiaRecomendacion {
    List<Vendible> recomendar(Cliente cliente, Historial historial);
}
