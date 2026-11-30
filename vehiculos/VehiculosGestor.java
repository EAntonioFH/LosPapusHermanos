package vehiculos;

public abstract class VehiculosGestor
{
    public static void consultarVeehiculos()
    {
        System.out.println("\n\tTransporte de trabajadores:");

        for(Vehiculo carroza:VehiculosDatos.obtenerRegistro().getTrabajadores())
            System.out.println(carroza);

        System.out.println("\n\tTransporte particulares:");

        for(Vehiculo carroza:VehiculosDatos.obtenerRegistro().getParticulares())
            System.out.println(carroza);

        System.out.println("\n\tTransporte de mercancias:");

        for(Vehiculo carroza:VehiculosDatos.obtenerRegistro().getMercancias())
            System.out.println(carroza);
    }

    public static void registrarTransporteMercancia(int capacidad, float precio, boolean disponible, String placa, String marca, boolean permisosFronterisos)
    {
        try
        {
            if(capacidad < 50)
                throw new DatosInvalidosException("Carga maxima no aceptable");

            VehiculosDatos.obtenerRegistro().insertarMercancias(new TransporteMercancia(capacidad, precio, disponible, placa, marca, permisosFronterisos));
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
        catch(DatosInvalidosException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void registrarTransportePersonal(int capacidad, float precio, boolean disponible, String placa, String marca, int parados)
    {
        try
        {
            if(capacidad < 2 || parados < 0)
                throw new DatosInvalidosException("Espacio inexistente para los trabajadores");

            VehiculosDatos.obtenerRegistro().insertarTabajadores(new TransportePersonal(capacidad, precio, disponible, placa, marca, parados));
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
        catch(DatosInvalidosException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void registrarTransporteParticular(int capacidad, float precio, boolean disponible, String placa, String marca, int velMax)
    {
        try
        {
            if(capacidad < 2 || capacidad > 4)
                throw new DatosInvalidosException("Espacio inexistente para las piernas");
            if(velMax < 250)
                throw new DatosInvalidosException("No puede ser una carcacha, velocidad invalida");

            VehiculosDatos.obtenerRegistro().insertarParticulares(new TransporteParticular(capacidad, precio, disponible, placa, marca, velMax));
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
        catch(DatosInvalidosException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarTransporteMercanciaDisponible(String placas)
    {
        try
        {
            TransporteMercancia carroza = VehiculosDatos.obtenerRegistro().buscarMercancia(placas);

            carroza.cambiarDisponible();
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarTransporteMercanciaPermisos(String placas)
    {
        try
        {
            TransporteMercancia carroza = VehiculosDatos.obtenerRegistro().buscarMercancia(placas);

            carroza.cambiarPrermisosFronterisos();
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarTransportePersonalDisponible(String placas)
    {
        try
        {
            TransportePersonal carroza = VehiculosDatos.obtenerRegistro().buscarTrabajadores(placas);

            carroza.cambiarDisponible();
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarTransporteParticularDisponible(String placas)
    {
        try
        {
            TransporteParticular carroza = VehiculosDatos.obtenerRegistro().buscarParticular(placas);

            carroza.cambiarDisponible();
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarTransporteParticularVelMax(String placas, int velMax)
    {
        try
        {
            TransporteParticular carroza = VehiculosDatos.obtenerRegistro().buscarParticular(placas);

            if(velMax < 250)
                throw new DatosInvalidosException("No puede ser una carcacha, velocidad invalida");

            carroza.velMax = velMax;
            VehiculosDatos.obtenerRegistro().vaciarVehiculos();
        }
        catch(DatosInvalidosException e)
        {
            System.out.println(e.getMessage());
        }
        catch(VehiculoDuplicadoException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
