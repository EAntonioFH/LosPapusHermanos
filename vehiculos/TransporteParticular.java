package vehiculos;

import vehiculos.Vehiculo;
import java.util.Objects;

class TransporteParticular extends Vehiculo
{
    int velMax;
    static int cantidad = 0;

    TransporteParticular(int capacidad, float precio, boolean disponible, String placa, String marca, int velMax)
    {
        super(capacidad, precio, disponible, placa, marca);
        this.velMax = velMax;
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
        
        TransporteParticular lambo = (TransporteParticular) o;
        return Objects.equals(id, lambo.id);
    }

    @Override
    public String toString()
    {
        return super.toString() + 
               "\nNumero de asientos: " + capacidad +
               "\nIdentificador: " + id;
    }
}