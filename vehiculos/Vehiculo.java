package vehiculos;

import java.util.Objects;
import java.io.Serializable;

abstract class Vehiculo implements Serializable
{
    int capacidad;
    float precio;
    boolean disponible;
    String placa;
    String marca;

    Vehiculo(int capacidad, float precio, boolean disponible, String placa, String marca){
        this.capacidad = capacidad;
        this.precio = precio;
        this.disponible = disponible;
        this.marca = marca;
        this.placa = placa;
    }

    void cambiarDisponible()
    {
        disponible = disponible && false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        
        Vehiculo carroza = (Vehiculo) o;
        return Objects.equals(placa, carroza.placa);
    }

    @Override
    public String toString()
    {
        return "\nMarca: " + marca +
               "\nCosto: " + precio +
               "\nPlaca: " + placa +
               "\nDisponible: " + (disponible? "Si":"No");
    }
}