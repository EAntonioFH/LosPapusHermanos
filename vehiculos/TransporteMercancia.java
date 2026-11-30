package vehiculos;

import vehiculos.Vehiculo;
import java.util.Objects;

class TransporteMercancia extends Vehiculo
{
    boolean permisosFronterisos;
    static int cantidad = 0;

    TransporteMercancia(int capacidad, float precio, boolean disponible, String placa, String marca, boolean permisosFronterisos)
    {
        super(capacidad, precio, disponible, placa, marca);
        this.permisosFronterisos = permisosFronterisos;
    }

    void cambiarPrermisosFronterisos()
    {
        permisosFronterisos = permisosFronterisos && false;
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nCapacidad maxima de transporte: " + capacidad;
    }
}