package almacen;

import almacen.*;

public abstract class AlmacenGestor
{
    public static void consultarArticulos()
    {
        for(Articulo producto:ArticulosDatos.obtenerRegistro().getProductos().values())
            System.out.println(producto);
    }

    public static void modificarArticuloPeso(String producto, float peso)
    {
        ArticulosDatos.obtenerRegistro().getProductos().get(producto).peso = peso;
    }

    public static void modificarArticuloDescripcion(String producto, String descripcion)
    {
        ArticulosDatos.obtenerRegistro().getProductos().get(producto).descripcion = descripcion;
    }

    public static void ingresarArticulo(String nombre, float peso, String descripcion)
    {
        ArticulosDatos.obtenerRegistro().insertarProducto( new Articulo(nombre, descripcion, peso) );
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
            Articulo elemento = ArticulosDatos.obtenerRegistro().getProductos().get(producto);

            if(elemento == null)
                throw new AlmacenException("Producto no existente");

            int valorAnterior = aurera.listaArticulos.get(elemento);

            aurera.listaArticulos.replace(elemento, valorAnterior + modificar);
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void ingresarArticuloAlmacen(String producto, String bodega)
    {
        try
        {
            Almacen aurera = AlmacenDatos.obtenerRegistro().buscarAlmacen(bodega);
            Articulo elemento = ArticulosDatos.obtenerRegistro().getProductos().get(producto);

            if(elemento == null)
                throw new AlmacenException("Producto no existente");

            aurera.listaArticulos.put(elemento, 0);

            AlmacenDatos.obtenerRegistro().insertarAlmacen(aurera);
        }
        catch(AlmacenException e)
        {
            System.out.println(e.getMessage());
        }
    }
}