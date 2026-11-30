package especias;

import especias.*;
import java.time.LocalDate;

public abstract class EspeciasGestor
{
    static int especias = 0;

    public static void consultarEspecias()
    {
        System.out.println("\nCantidad de Especias: " + especias + " Kg");
    }

    public static void consultarGanancias()
    {
        float total = 0;

        for(Ventas venta:VentasDatos.obtenerRegistro().getVentas())
            total += venta.ganancias;

        System.out.println("\nGanancias por ESPECIAS: $" + total);
    }

    public static void consultarVentas()
    {
        for(Ventas venta:VentasDatos.obtenerRegistro().getVentas())
            System.out.println(venta);
    }

    public static void modificarEspecias(int peso)
    {
        try
        {
            if(especias < peso)
                throw new EspeciasException("\nNo se puede perder lo que no se tiene");
            
            especias += peso;
        }
        catch(EspeciasException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void ingresarVenta(LocalDate fecha, float ganancias, int peso)
    {
        try
        {
            if(especias < peso)
                throw new EspeciasException("\nNo se puede perder lo que no se tiene");
            
            especias += peso;

            VentasDatos.obtenerRegistro().insertarVenta(new Ventas(fecha, ganancias, peso));
        }
        catch(EspeciasException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void elminarVenta(LocalDate fecha)
    {
        for(Ventas venta:VentasDatos.obtenerRegistro().obtenerVentas(fecha))
            VentasDatos.obtenerRegistro().getVentas().remove(venta);
    }
}