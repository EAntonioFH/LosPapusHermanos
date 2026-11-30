package almacen;

import java.io.*;
import java.util.HashMap;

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

    private static Almacen obtenerOCrearAlmacen(String nombre)
    {
        try
        {
            return AlmacenDatos.obtenerRegistro().buscarAlmacen(nombre);
        }
        catch(AlmacenException e)
        {
            Almacen nuevo = new Almacen(nombre, new HashMap<>());
            AlmacenDatos.obtenerRegistro().insertarAlmacen(nuevo);
            return nuevo;
        }
    }

    public static void ingresarAlmacen(String nombre)
    {
        obtenerOCrearAlmacen(nombre);
        AlmacenDatos.obtenerRegistro().vaciarAlmacenes();
    }

    //Cargador para demostraciones. Cada linea del archivo:
    public static void cargarDesdeArchivo(String ruta)
    {
        int cargados = 0;

        try(BufferedReader lectura = new BufferedReader(new FileReader(ruta)))
        {
            String linea;

            while((linea = lectura.readLine()) != null)
            {
                if(linea.isBlank() || linea.startsWith("#"))
                    continue;

                String[] datos = linea.split(",");

                try
                {
                    String nombre = datos[0].trim();
                    float peso = Float.parseFloat(datos[1].trim());
                    String descripcion = datos[2].trim();

                    ArticulosDatos.obtenerRegistro().insertarProducto( new Articulo(nombre, descripcion, peso) );

                    if(datos.length >= 5)
                    {
                        Almacen bodega = obtenerOCrearAlmacen(datos[3].trim());
                        Articulo producto = ArticulosDatos.obtenerRegistro().getProductos().get(nombre);

                        bodega.listaArticulos.put(producto, Integer.parseInt(datos[4].trim()));
                    }

                    cargados++;
                }
                catch(NumberFormatException | ArrayIndexOutOfBoundsException e)
                {
                    System.out.println("Linea invalida, se omite: " + linea);
                }
            }

            ArticulosDatos.obtenerRegistro().vaciarProductos();
            AlmacenDatos.obtenerRegistro().vaciarAlmacenes();

            System.out.println("Articulos cargados: " + cargados);
        }
        catch(IOException e)
        {
            System.out.println("No se pudo leer el archivo " + ruta);
        }
    }
}
