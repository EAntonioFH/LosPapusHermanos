package vehiculos;

import vehiculos.Vehiculo;
import java.util.Objects;

class TransportePersonal extends Vehiculo
{
    int parados;
    static int cantidad = 0;

    TransportePersonal(int capacidad, float precio, boolean disponible, String placa, String marca, int parados)
    {
        super(capacidad, precio, disponible, placa, marca);
        this.parados = parados;
        cantidad++;
        id = hashCode();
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
        
        TransportePersonal furgo = (TransportePersonal) o;
        return Objects.equals(id, furgo.id);
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nAsientos disponibles: " + capacidad +
               "\nViajeros a pie: " + parados +
               "\nIdentificador: " + id ;
    }
}