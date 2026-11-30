package vehiculos;

import java.util.ArrayList;
import java.io.*;
import vehiculos.Vehiculo;
import vehiculos.TransporteMercancia;
import vehiculos.TransporteParticular;
import vehiculos.TransportePersonal;
import vehiculos.VehiculoDuplicadoException;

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

    ArrayList<TransportePersonal> getTrabajadores()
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

    void insertarMercancias(TransporteMercancia carroza) throws VehiculoDuplicadoException
    {
        int inicio = 0;
        int fin = mercancias.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 
            int compara = mercancias.get(medio).placa.compareToIgnoreCase(carroza.placa);

            if(compara >  0)
                inicio = medio + 1;
            else if(compara == 0)
                throw new VehiculoDuplicadoException("Carroza duplicada");
            else
                fin = medio;            
        }

        mercancias.add(inicio, carroza);
    }
    
    void insertarTabajadores(TransportePersonal carroza) throws VehiculoDuplicadoException
    {
        int inicio = 0;
        int fin = trabajadores.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 
            int compara = trabajadores.get(medio).placa.compareToIgnoreCase(carroza.placa);

            if(compara > 0)
                inicio = medio + 1;
            else if(compara == 0)
                throw new VehiculoDuplicadoException("Carroza duplicada");
            else
                fin = medio;            
        }

        trabajadores.add(inicio, carroza);
    }

    void insertarParticulares(TransporteParticular carroza) throws VehiculoDuplicadoException
    {
        int inicio = 0;
        int fin = particulares.size();

        while(inicio < fin)
        {
            int medio = (inicio + fin) / 2; 
            int compara = particulares.get(medio).placa.compareToIgnoreCase(carroza.placa);

            if(compara > 0)
                inicio = medio + 1;
            else if(compara == 0)
                throw new VehiculoDuplicadoException("Carroza duplicada");
            else
                fin = medio;            
        }

        particulares.add(inicio, carroza);
    }

    TransporteParticular buscarParticular(String placa) throws VehiculoDuplicadoException
    {
        for(Vehiculo carroza:particulares)
            if(carroza.placa.equals(placa))
                return (TransporteParticular) carroza;

        throw new VehiculoDuplicadoException("No existie");
    }

    TransportePersonal buscarTrabajadores(String placa) throws VehiculoDuplicadoException
    {
        for(Vehiculo carroza:trabajadores)
            if(carroza.placa.equals(placa))
                return (TransportePersonal) carroza;

        throw new VehiculoDuplicadoException("No existie");
    }

    TransporteMercancia buscarMercancia(String placa) throws VehiculoDuplicadoException
    {
        for(Vehiculo carroza:mercancias)
            if(carroza.placa.equals(placa))
                return (TransporteMercancia) carroza;

        throw new VehiculoDuplicadoException("No existie");
    }
}