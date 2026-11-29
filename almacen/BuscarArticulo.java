package almacen;

import almacen.Articulo;

interface BuscarArticulo
{
    void ingresar(Articulo producto);
    Articulo obtener(String nombre);
}