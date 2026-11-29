package almacen;

import almacen.Articulo;
import java.util.HashMap;

class Almacen
{
    String nombre;
    HashMap<Articulo,int> listaArticulos;

    Almacen(String nombre)
    {
        this.nombre = nombre;
        listaArticulos = AlmacenDatos.obtenerLista();
    }

    /*static Articulo obtenerArticulo(String nombre, String descripcion, float peso)
    {
        if( !ArticulosDatos.contiene(nombre) )
        {
            Articulo producto = new Articulo(nombre, descripcion, peso);
            ArticulosDatos.ingresar(producto);
        }
        
        return ArticulosDatos.obtener(nombre);
    }*/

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

}