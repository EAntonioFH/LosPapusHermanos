package especias;

import java.io.*;
import java.util.ArrayList;
import java.time.LocalDate;
import especias.Ventas;

class VentasDatos
{
    private ArrayList<Ventas> ventas;
    private static String ruta = "archivoVentas.dat";
    private static VentasDatos instancia = null;

    private VentasDatos()
    {
        confirmarArchivo();
        ventas = obtenerVentas();
    }

    static VentasDatos obtenerRegistro()
    {
        if(instancia == null)
            instancia = new VentasDatos();

        return instancia;
    }

    //getter de ventas
    ArrayList<Ventas> getVentas()
    {
        return ventas;
    }

    private void confirmarArchivo()
    {
        File registro = new File(ruta);

        if(!registro.exists())
        {
            try(ObjectOutputStream nuevoRegistro = new ObjectOutputStream( new FileOutputStream(registro) );)
            {}
            catch(IOException e)
            {
                System.out.println("No se pudo crear el archivo");
            }
        }
    }

    private ArrayList<Ventas> obtenerVentas()
    {
        ArrayList<Ventas> registro = new ArrayList<>();

        try(ObjectInputStream lectura = new ObjectInputStream( new FileInputStream(ruta) ))
        {
            while(true)
            {
                Ventas venta = (Ventas) lectura.readObject();
                registro.add(venta);
            }
        }
        catch(EOFException e)
        {
            //Yippie
        }
        catch(IOException e)
        {
            System.out.println("No se pudo leer el archivo");
        }
        catch(ClassNotFoundException e)
        {
            System.out.println("No se pudo leer el archivo");
        }


        return registro;
    }

    void vaciarVentas()
    {
        try(ObjectOutputStream vaciado = new ObjectOutputStream( new FileOutputStream(ruta, false) ))
        {
            for(Ventas venta:ventas)
                vaciado.writeObject(venta);
            
            vaciado.close();
        }
        catch(IOException e)
        {
            System.out.println("No se pudo almacenar valores en el archivo");
        }
    }

    void insertarVenta(Ventas venta)
    {
        int inicio = 0;
        int fin = ventas.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2;

            if( ventas.get(medio).fecha.isBefore( venta.fecha )  )
                inicio = medio + 1;
            else
                fin = medio;            
        }

        ventas.add(inicio, venta);
    }

    ArrayList<Ventas> obtenerVentas(LocalDate fecha)
    {
        ArrayList<Ventas> encontrados = new ArrayList<>();

        for(Ventas venta:ventas)
            if(venta.fecha.isEqual(fecha))
                encontrados.add(venta);

        return encontrados;
    } 
}