package vehiculos;

import java.util.Objects;
import java.io.Serializable;

abstract class Vehiculo implements Serializable
{
    int capacidad;
    float precio;
    boolean disponible;
    int id;
    String marca;

    Vehiculo(int capacidad, float precio, boolean disponible, String placa, String marca){
        this.capacidad = capacidad;
        this.precio = precio;
        this.disponible = disponible;
        this.marca = marca;
    }

    void cambiarDisponible()
    {
        disponible = disponible && false;
    }

    @Override
    public String toString()
    {
        return "\nMarca: " + marca +
               "\nCosto: " + precio +
               "\nDisponible: " + (disponible? "Si":"No");
    }
}