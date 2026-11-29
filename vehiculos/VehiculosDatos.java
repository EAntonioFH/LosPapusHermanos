package vehiculos;

import java.util.ArrayList;
import java.io.*;
import vehiculos.Vehiculo;
import vehiculos.TransporteMercancia;
import vehiculos.TransporteParticular;
import vehiculos.TransportePersonal;

class VehiculosDatos
{
    private ArrayList<TransporteMercancia> mercancias;
    private ArrayList<TransportePersonal> trabajadores;
    private ArrayList<TransporteParticular> particulares;
    private static String ruta = "archivoVehiculos.dat";
    private static VehiculosDatos instancia = null;

    private VehiculosDatos()
    {
        confirmarArchivo();
        mercancias = new ArrayList<>();
        trabajadores = new ArrayList<>();
        particulares = new ArrayList<>();
        obtenerVehiculos();
    }

    static VehiculosDatos obtenerRegistro()
    {
        if(instancia == null)
            instancia = new VehiculosDatos();

        return instancia;
    }

    //getters de Vehiculos
    ArrayList<TransporteMercancia> getMercancias()
    {
        return mercancias;
    }

    ArrayList<TransportePersonal> gettrabajadores()
    {
        return trabajadores;
    }

    ArrayList<TransporteParticular> getParticulares()
    {
        return particulares;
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

    private void obtenerVehiculos()
    {
        try(ObjectInputStream lectura = new ObjectInputStream( new FileInputStream(ruta) ))
        {
            while(true)
            {
                Vehiculo carroza = (Vehiculo) lectura.readObject();
                
                switch( carroza.getClass().getSimpleName() )
                {
                    case "TransporteMercancia":     mercancias.add((TransporteMercancia) carroza);
                        break;
                    case "TransportePersonal":      trabajadores.add((TransportePersonal) carroza);
                        break;
                    case "TransporteParticular":    particulares.add((TransporteParticular) carroza);
                        break;
                }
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
    }

    void vaciarVehiculos()
    {
        try(ObjectOutputStream vaciado = new ObjectOutputStream( new FileOutputStream(ruta, false) ))
        {
            for(Vehiculo carroza:mercancias)
                vaciado.writeObject(carroza);

            for(Vehiculo carroza:trabajadores)
                vaciado.writeObject(carroza);
            
            for(Vehiculo carroza:particulares)
                vaciado.writeObject(carroza);
            
            vaciado.close();
        }
        catch(IOException e)
        {
            System.out.println("No se pudo almacenar valores en el archivo");
        }
    }

    void insertarMercancias(TransporteMercancia carroza)
    {
        int inicio = 0;
        int fin = mercancias.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 

            if(carroza.id > mercancias.get(medio).id )
                inicio = medio + 1;
            else
                fin = medio;            
        }

        mercancias.add(inicio, carroza);
    }
    
    void insertarTabajadores(TransportePersonal carroza)
    {
        int inicio = 0;
        int fin = trabajadores.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 

            if(carroza.id > trabajadores.get(medio).id )
                inicio = medio + 1;
            else
                fin = medio;            
        }

        trabajadores.add(inicio, carroza);
    }

    void insertarParticulares(TransporteParticular carroza)
    {
        int inicio = 0;
        int fin = particulares.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 

            if(carroza.id > particulares.get(medio).id )
                inicio = medio + 1;
            else
                fin = medio;            
        }

        particulares.add(inicio, carroza);
    }
}