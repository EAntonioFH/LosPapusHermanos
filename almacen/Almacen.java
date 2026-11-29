package almacen;

import java.util.HashMap;
import java.util.Objects;
import java.io.Serializable;
import almacen.Articulo;

class Almacen implements Serializable
{
    String nombre;
    HashMap<Articulo,Integer> listaArticulos;

    Almacen(String nombre, HashMap<Articulo,Integer> listaArticulos)
    {
        this.nombre = nombre;
        this.listaArticulos = listaArticulos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        
        Almacen bodega = (Almacen) o;
        return Objects.equals(nombre, bodega.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public String toString()
    {
        String productos = "";

        for(Articulo producto : listaArticulos.keySet())
            productos += "\n" + producto.nombre + ": " + listaArticulos.get(producto);

        return "\n\tAlmacen " + nombre + productos;
    }
}