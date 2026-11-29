package almacen;

import almacen.Articulo;
import almacen.BuscarArticulo;
import java.util.HashMap;

class ArticulosDatos implements BuscarArticulo
{
    private HashMap<String,Articulo> productosCache;
    private BuscarArticulo registro;
    private instancia = null;

    private ArticulosDatos();
    {
        this.productosCache = new HashMap<>();
        this.registro = ArchivoArticulos.getInstancia();
    }

    static ArticulosDatos getInstancia()
    {
        if(instancia == null)
            instancia = new ArticulosDatos();

        return instancia;
    }

    @Override
    void ingresar(Articulo producto)
    {
        obtener(producto);
    }

    @Override
    Articulo obtener(String nombre)
    {
        if( !productosCache.containsKey(nombre) )
            registro.obtener(nombre).forEach( (clave, valor) -> productosCache.putIfAbsent(clave,valor) );
        
        return productosCache.get(nombre);
    }

}