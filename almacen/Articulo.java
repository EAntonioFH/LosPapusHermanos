package almacen;

import java.io.Serializable;
import java.util.Objects;

public class Articulo implements Serializable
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
    public String toString()
    {
        return "\n\tNombre: " + nombre +
               "\n\tDescripcion: " + descripcion +
               "\n\tPeso: " + peso;
    }
}