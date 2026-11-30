package almacen;

public abstract class AlmacenGestor
{
    public static void consultarArticulos()
    {
        for(Articulo producto:ArticulosDatos.obtenerRegistro().getProductos().values())
            System.out.println(producto);
    }

    private static Articulo buscarArticulo(String nombre) throws AlmacenException
    {
        Articulo elemento = ArticulosDatos.obtenerRegistro().getProductos().get(nombre);

        if(elemento == null)
            throw new AlmacenException("Producto no existente");

        return elemento;
    }

    public static void modificarArticuloPeso(String producto, float peso)
    {
        try
        {
            buscarArticulo(producto).peso = peso;
            ArticulosDatos.obtenerRegistro().vaciarProductos();
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarArticuloDescripcion(String producto, String descripcion)
    {
        try
        {
            buscarArticulo(producto).descripcion = descripcion;
            ArticulosDatos.obtenerRegistro().vaciarProductos();
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void ingresarArticulo(String nombre, float peso, String descripcion)
    {
        ArticulosDatos.obtenerRegistro().insertarProducto( new Articulo(nombre, descripcion, peso) );
        ArticulosDatos.obtenerRegistro().vaciarProductos();
    }

    public static void consultarAlmacenes()
    {
        for(Almacen bodega:AlmacenDatos.obtenerRegistro().getAlmacenes())
            System.out.println(bodega);
    }

    public static void modificarAlmacenArticulo(String bodega, String producto, int modificar)
    {
        try
        {
            Almacen aurera = AlmacenDatos.obtenerRegistro().buscarAlmacen(bodega);
            Articulo elemento = buscarArticulo(producto);

            Integer valorAnterior = aurera.listaArticulos.get(elemento);

            if(valorAnterior == null)
                throw new AlmacenException("El almacen no tiene ese articulo");

            if(valorAnterior + modificar < 0)
                throw new AlmacenException("No se puede perder lo que no se tiene");

            aurera.listaArticulos.replace(elemento, valorAnterior + modificar);

            AlmacenDatos.obtenerRegistro().vaciarAlmacenes();
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void ingresarArticuloAlmacen(String producto, String bodega)
    {
        try
        {
            Almacen aurera = AlmacenDatos.obtenerRegistro().buscarAlmacen(bodega);
            Articulo elemento = buscarArticulo(producto);

            aurera.listaArticulos.putIfAbsent(elemento, 0);

            AlmacenDatos.obtenerRegistro().vaciarAlmacenes();
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
