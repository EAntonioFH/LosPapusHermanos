package almacen;

import almacen.proxy.ArticulosDatos;

public class Articulo
{
    String nombre;
    String descripcion;
    float peso;

    Articulo(String nombre, String descripcion, float peso)
    {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.peso = peso;
    }

    static Articulo obtenerArticulo(String nombre, String descripcion, float peso)
    {
        if( !ArticulosDatos.contiene(nombre) )
        {
            Articulo producto = new Articulo(nombre, descripcion, peso);
            ArticulosDatos.ingresar(producto);
        }
        
        return ArticulosDatos.obtener(nombre);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        
        Articulo producto = (Articulo) o;
        return Objects.equals(nombre, producto.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public toString()
    {
        return "\n\tNombre: " + nombre +
               "\n\tDescripcion: " + descripcion +
               "\n\tPeso: " + peso;
    }
}