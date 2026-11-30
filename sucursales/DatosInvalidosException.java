package sucursales;

public class DatosInvalidosException extends Exception
{
    public DatosInvalidosException(String message)
    {
        super("Datos invalidos: " + message);
    }
}