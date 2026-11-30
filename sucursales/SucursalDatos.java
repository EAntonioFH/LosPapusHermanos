package sucursales;

import java.util.ArrayList;
import java.io.*;
import sucursales.Sucursal;
import sucursales.SucursalRegistradaException;

class SucursalDatos
{
    private ArrayList<Sucursal> sucursales;
    private static String ruta = "archivoSucursales.dat";
    private static SucursalDatos instancia = null;

    private SucursalDatos()
    {
        confirmarArchivo();
        sucursales = obtenerSucursales();
    }

    static SucursalDatos obtenerRegistro()
    {
        if(instancia == null)
            instancia = new SucursalDatos();

        return instancia;
    }

    //getter de sucursales
    ArrayList<Sucursal> getSucursales()
    {
        return sucursales;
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

    private ArrayList<Sucursal> obtenerSucursales()
    {
        ArrayList<Sucursal> registro = new ArrayList<>();

        try(ObjectInputStream lectura = new ObjectInputStream( new FileInputStream(ruta) ))
        {
            while(true)
            {
                Sucursal local = (Sucursal) lectura.readObject();
                registro.add(local);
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

    void vaciarSucursales()
    {
        try(ObjectOutputStream vaciado = new ObjectOutputStream( new FileOutputStream(ruta, false) ))
        {
            for(Sucursal sucursal:sucursales)
                vaciado.writeObject(sucursal);
            
            vaciado.close();
        }
        catch(IOException e)
        {
            System.out.println("No se pudo almacenar valores en el archivo");
        }
    }

    void insertarSucursal(Sucursal sucursal) throws SucursalRegistradaException
    {
        int inicio = 0;
        int fin = sucursales.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2;
            int compara = sucursales.get(medio).getZona().compareToIgnoreCase(sucursal.getZona()); 

            if(compara > 0 )
                inicio = medio + 1;
            else if(compara == 0)
                throw new SucursalRegistradaException("Ya hay una sucursal en esa zona");
            else
                fin = medio;            
        }

        sucursales.add(inicio, sucursal);
    }

    Sucursal buscarSucursal(String zona) throws SucursalRegistradaException
    {
        int inicio = 0;
        int fin = sucursales.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2;
            int compara = sucursales.get(medio).getZona().compareToIgnoreCase(zona); 

            if(compara > 0 )
                inicio = medio + 1;
            else if(compara == 0)
                return sucursales.get(medio);
            else
                fin = medio;            
        }

        throw new SucursalRegistradaException("No hay una sucursal en esa zona");
    }
}