package negocio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Vendedor implements Serializable { //implementa serializable

    // Atributos Privados
    private String nombre;
    private String legajo;
    private List<Vehiculo> ventasRealizadas; // Historial de ventas

    //  Constructor Vacío (Obligatorio JavaBean)
    public Vendedor() { 
    }

    // Constructor con datos
    public Vendedor(String nombre, String legajo) {
        this.nombre = nombre;
        this.legajo = legajo;
        this.ventasRealizadas = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public String getLegajo() { 
        return legajo; 
    }
    public void setLegajo(String legajo) { 
        this.legajo = legajo; 
    }

    public List<Vehiculo> getVentasRealizadas() { 
        return ventasRealizadas; 
    }
    public void setVentasRealizadas(List<Vehiculo> ventasRealizadas) { 
        this.ventasRealizadas = ventasRealizadas; 
    }

    // Método extra para facilitar agregar una venta
    public void registrarVenta(Vehiculo v) {
        this.ventasRealizadas.add(v);
    }
    
    @Override
    public String toString() {
        return "Vendedor: " + nombre + " (Ventas: " + ventasRealizadas.size() + ")";
    }
}