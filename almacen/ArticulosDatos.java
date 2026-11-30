package almacen;

import java.io.*;
import java.util.HashMap;
import almacen.Articulo;

class ArticulosDatos
{
    private HashMap<String,Articulo> productos;
    private static String ruta = "archivoArticulos.dat";
    private static ArticulosDatos instancia = null;

    private ArticulosDatos()
    {
        confirmarArchivo();
        productos = obtenerProductos();
    }

    static ArticulosDatos obtenerRegistro()
    {
        if(instancia == null)
            instancia = new ArticulosDatos();

        return instancia;
    }

    //getter de productos
    HashMap<String,Articulo> getProductos()
    {
        return productos;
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

    private HashMap<String,Articulo> obtenerProductos()
    {
        HashMap<String,Articulo> registro = new HashMap<>();

        try(ObjectInputStream lectura = new ObjectInputStream( new FileInputStream(ruta) ))
        {
            while(true)
            {
                Articulo producto = (Articulo) lectura.readObject();
                registro.put(producto.nombre, producto);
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

    void vaciarProductos()
    {
        try(ObjectOutputStream vaciado = new ObjectOutputStream( new FileOutputStream(ruta, false) ))
        {
            for(Articulo producto:productos.values())
                vaciado.writeObject(producto);
            
            vaciado.close();
        }
        catch(IOException e)
        {
            System.out.println("No se pudo almacenar valores en el archivo");
        }
    }

    void insertarProducto(Articulo producto)
    {
        if(!productos.containsKey(producto.nombre))
            productos.putIfAbsent(producto.nombre, producto);
        else
            productos.replace(producto.nombre, producto);
    }

}