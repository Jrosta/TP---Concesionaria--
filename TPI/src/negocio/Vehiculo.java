package negocio;

import java.io.Serializable;

public abstract class Vehiculo implements Serializable {
    private String Modelo;
    private String Marca;
    private int Año;
    private boolean Usado;
    private Color color;

    public Vehiculo () {}

    public Vehiculo(String modelo, String marca, int año, boolean usado, Color color) {
    this.Modelo = modelo;
    this.Marca = marca;
    this.Año = año;
    this.Usado = usado;
    this.color = color;
    }

    public String getModelo () {
        return Modelo;
    }

    public String getMarca () {
        return Marca;
    }

    public int getAño() {
        return Año;
    }

    public boolean getUsado () {
        return Usado;
    }

    public Color getColor() {
        return color;
    }

    //Metodos setters 

    public void setModelo (String modelo) {
        this.Modelo = modelo;
    }

    public void setMarca (String marca) {
        this.Marca = marca;
    }

    public void setAño (int año) {
        this.Año = año;
    }

    public void setUsado (boolean usado) {
        this.Usado = usado;
    }

    public void setColor (Color color) {
        this.color = color;
    }

    @Override
    public String toString() {
        // Devuelve los datos básicos: Marca, Modelo, Año y Color
        return "Vehículo: " + Modelo + ", " + Marca + ", " + Año + ", Color: " + color;
}

}
