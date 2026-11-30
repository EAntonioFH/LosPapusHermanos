package vehiculos;

import vehiculos.Vehiculo;
import java.util.Objects;

class TransportePersonal extends Vehiculo
{
    int parados;

    TransportePersonal(int capacidad, float precio, boolean disponible, String placa, String marca, int parados)
    {
        super(capacidad, precio, disponible, placa, marca);
        this.parados = parados;
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nAsientos disponibles: " + capacidad +
               "\nViajeros a pie: " + parados;
    }
}