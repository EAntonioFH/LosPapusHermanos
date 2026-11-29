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
        cantidad++;
        id = hashCode();
    }

    void cambiarPrermisosFronterisos()
    {
        permisosFronterisos = permisosFronterisos && false;
    }


    @Override
    public int hashCode()
    {
        return Objects.hash(cantidad, marca);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        
        TransporteMercancia camion = (TransporteMercancia) o;
        return Objects.equals(id, camion.id);
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nCapacidad maxima de transporte: " + capacidad +
               "\nIdentificador: " + id ;
    }
}