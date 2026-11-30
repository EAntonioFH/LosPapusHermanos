package vehiculos;

import vehiculos.Vehiculo;
import java.util.Objects;

class TransporteParticular extends Vehiculo
{
    int velMax;

    TransporteParticular(int capacidad, float precio, boolean disponible, String placa, String marca, int velMax)
    {
        super(capacidad, precio, disponible, placa, marca);
        this.velMax = velMax;
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nNumero de asientos: " + capacidad;
    }
}