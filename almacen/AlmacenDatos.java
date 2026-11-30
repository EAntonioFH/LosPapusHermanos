package almacen;

import java.util.ArrayList;
import java.io.*;
import almacen.Articulo;

class AlmacenDatos
{
    private ArrayList<Almacen> almacenes;
    private static String ruta = "archivoAlmacenes.dat";
    private static AlmacenDatos instancia = null;

    private AlmacenDatos()
    {
        confirmarArchivo();
        almacenes = obtenerAlmacenes();
    }

    static AlmacenDatos obtenerRegistro()
    {
        if(instancia == null)
            instancia = new AlmacenDatos();

        return instancia;
    }

    //getter de almacenes
    ArrayList<Almacen> getAlmacenes()
    {
        return almacenes;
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

    private ArrayList<Almacen> obtenerAlmacenes()
    {
        ArrayList<Almacen> registro = new ArrayList<>();

        try(ObjectInputStream lectura = new ObjectInputStream( new FileInputStream(ruta) ))
        {
            while(true)
            {
                Almacen local = (Almacen) lectura.readObject();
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

    void vaciarAlmacenes()
    {
        try(ObjectOutputStream vaciado = new ObjectOutputStream( new FileOutputStream(ruta, false) ))
        {
            for(Almacen almacen:almacenes)
                vaciado.writeObject(almacen);
            
            vaciado.close();
        }
        catch(IOException e)
        {
            System.out.println("No se pudo almacenar valores en el archivo");
        }
    }

    void insertarAlmacen(Almacen almacen)
    {
        int inicio = 0;
        int fin = almacenes.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2;
            int compara = almacenes.get(medio).nombre.compareToIgnoreCase(almacen.nombre); 

            if(compara > 0 )
                inicio = medio + 1;
            else
                fin = medio;            
        }

        almacenes.add(inicio, almacen);
    }

    
    Almacen buscarAlmacen(String nombre) throws AlmacenException
    {
        int inicio = 0;
        int fin = almacenes.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2;
            int compara = almacenes.get(medio).nombre.compareToIgnoreCase(nombre); 

            if(compara > 0 )
                inicio = medio + 1;
            else if(compara == 0)
                return almacenes.get(medio);
            else
                fin = medio;            
        }

        throw new AlmacenException("No se encontró el almacen");
    }
}