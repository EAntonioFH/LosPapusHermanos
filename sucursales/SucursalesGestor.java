package sucursales;

public abstract class SucursalesGestor{

    public static void modificarEmpleados(String zona, int empleados)
    {
        try
        {
            Sucursal sucursal = SucursalDatos.obtenerRegistro().buscarSucursal(zona);

            if(empleados < 0)
                sucursal.despedir(-empleados);
            else
                sucursal.contratar(empleados);

            SucursalDatos.obtenerRegistro().vaciarSucursales();
        }
        catch(SucursalRegistradaException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarM2(String zona, int m2)
    {
        try
        {
            Sucursal sucursal = SucursalDatos.obtenerRegistro().buscarSucursal(zona);

            if(m2 < 0)
                sucursal.derrumbar(-m2);
            else
                sucursal.expandirse(m2);

            SucursalDatos.obtenerRegistro().vaciarSucursales();
        }
        catch(SucursalRegistradaException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarGanancias(String zona, float ganancias)
    {
        try
        {
            Sucursal sucursal = SucursalDatos.obtenerRegistro().buscarSucursal(zona);

            sucursal.setIngresos(ganancias);

            SucursalDatos.obtenerRegistro().vaciarSucursales();
        }
        catch(SucursalRegistradaException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void ingresarSucursal(String zona, int cantidadEmpleados, float tamLocal, float ingresos)
    {
        try
        {
            if(tamLocal < 5)
                throw new DatosInvalidosException("No hay espacio para los pollos :(");

            SucursalDatos.obtenerRegistro().insertarSucursal( new Sucursal(zona, cantidadEmpleados, tamLocal, ingresos) );

            SucursalDatos.obtenerRegistro().vaciarSucursales();
        }
        catch(DatosInvalidosException e)
        {
            System.out.println(e.getMessage());
        }
        catch(SucursalRegistradaException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void consultarSucursales()
    {
        for(Sucursal local:SucursalDatos.obtenerRegistro().getSucursales())
            System.out.println(local);
    }

    public static void consultarSucursale(String zona)
    {
        try
        {
            System.out.println( SucursalDatos.obtenerRegistro().buscarSucursal(zona) );
        }
        catch(SucursalRegistradaException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void consultarGanancias()
    {
        float total = 0;

        for(Sucursal local:SucursalDatos.obtenerRegistro().getSucursales())
            total += local.getIngresos();

        System.out.println("\nGanancias de los locales: $" + total);
    }
}
