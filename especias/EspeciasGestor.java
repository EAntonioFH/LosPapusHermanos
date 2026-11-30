package especias;

import java.io.*;
import java.time.LocalDate;
import java.util.Scanner;

public abstract class EspeciasGestor
{
    private static final String ruta = "archivoEspecias.txt";

    static int especias = cargarEspecias();

    private static int cargarEspecias()
    {
        try(Scanner lectura = new Scanner(new File(ruta)))
        {
            return lectura.nextInt();
        }
        catch(Exception e)
        {
            return 0;
        }
    }

    private static void guardarEspecias()
    {
        try(PrintWriter escritura = new PrintWriter(ruta))
        {
            escritura.println(especias);
        }
        catch(IOException e)
        {
            System.out.println("No se pudo guardar la cantidad de especias");
        }
    }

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
            if(especias + peso < 0)
                throw new EspeciasException("\nNo se puede perder lo que no se tiene");

            especias += peso;
            guardarEspecias();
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
                throw new EspeciasException("\nNo se puede vender lo que no se tiene");

            especias -= peso;

            VentasDatos.obtenerRegistro().insertarVenta(new Ventas(fecha, ganancias, peso));

            VentasDatos.obtenerRegistro().vaciarVentas();
            guardarEspecias();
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

        VentasDatos.obtenerRegistro().vaciarVentas();
    }
}
