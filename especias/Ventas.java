package especias;

import java.time.LocalDate;
import java.io.Serializable;

class Ventas implements Serializable
{
    LocalDate fecha;
    float ganancias;
    int peso;

    Ventas(LocalDate fecha, float ganancias, int peso)
    {
        this.fecha = fecha;
        this.ganancias = ganancias;
        this.peso = peso;
    }

    @Override
    public String toString()
    {
        return "\n[ " + fecha +" ]: \n\tESPECIAS(Kg): " + peso + "\n\tGanancia: " + ganancias;
    }
}