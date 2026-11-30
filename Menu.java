import java.util.Scanner;
import java.time.LocalDate;

import almacen.AlmacenGestor;
import especias.EspeciasGestor;
import sucursales.SucursalesGestor;
import vehiculos.VehiculosGestor;

public class Menu
{
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args)
    {
        String[] principal = {"Los pollos hermanos", "Administrar Almacenes", "Administrar vehiculos", "Administrar sucursales", "Salir"};
        String opcion;

        do
        {
            opcion = menu(principal);

            switch(opcion)
            {
                case "1":       almacenes();
                    break;
                case "2":       vehiculos();
                    break;
                case "3":       sucursales();
                    break;
                case "4":       System.out.println("Que tenga buen día ;)");
                    break;
                case "FR1NG":   especias();
                    break;
                default:        System.out.println("Opcion equivocada");
                    break;
            }

        }while(!opcion.equals("4"));
    }

    public static void almacenes()
    {
        String[] principal = {"Almacenes", "Consultar Almacenes", "Consultar Articulos", "Modificar peso Articulo", "Modificar Descripcion Articulo", "Ingresar Articulo", "Ingresar articulo a Almacen", "Modificar cantidad Articulos", "Salir"};
        String opcion;

        do
        {
            opcion = menu(principal);

            try
            {
                switch(opcion)
                {
                    case "1":   AlmacenGestor.consultarAlmacenes();
                        break;
                    case "2":   AlmacenGestor.consultarArticulos();
                        break;
                    case "3":   {
                                    String articulo = entrada("Ingresa el articulo a modificar");
                                    float peso = Float.parseFloat(entrada("Ingresa el nuevo peso"));
                                    AlmacenGestor.modificarArticuloPeso(articulo, peso);
                                }
                        break;
                    case "4":   {
                                    String articulo = entrada("Ingresa el articulo a modificar");
                                    String descripcion = entrada("Ingresa la nueva descripcion");
                                    AlmacenGestor.modificarArticuloDescripcion(articulo, descripcion);
                                }
                        break;
                    case "5":   {   //la opcion que faltaba
                                    String nombre = entrada("Ingresa el nombre del articulo");
                                    float peso = Float.parseFloat(entrada("Ingresa el peso"));
                                    String descripcion = entrada("Ingresa la descripcion");
                                    AlmacenGestor.ingresarArticulo(nombre, peso, descripcion);
                                }
                        break;
                    case "6":   {
                                    String bodega = entrada("Ingresa el nombre del almacen");
                                    String producto = entrada("Ingresa el articulo a ingresar");
                                    AlmacenGestor.ingresarArticuloAlmacen(producto, bodega);
                                }
                        break;
                    case "7":   {
                                    String bodega = entrada("Ingresa el nombre del almacen");
                                    String producto = entrada("Ingresa el articulo a modificar");
                                    int cantidad = Integer.parseInt(entrada("Ingresa la cantidad que se le modifica al almacen (negativo para quitar)"));
                                    AlmacenGestor.modificarAlmacenArticulo(bodega, producto, cantidad);
                                }
                        break;
                    case "8":   System.out.println("Regresando...");
                        break;
                    case "DEMO": AlmacenGestor.cargarDesdeArchivo("articulosDemo.csv");
                        break;
                    default:    System.out.println("Opcion equivocada");
                        break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Dato invalido, intenta de nuevo");
            }

        }while(!opcion.equals("8"));
    }

    public static void vehiculos()
    {
        String[] principal = {"Vehiculos", "Consultar vehiculos", "Registrar transporte trabajadores", "Registrar transporte Particular", "Registrar transporte Mercancia", "Modificar Disponibilidad (transporte trabajadores)", "Modificar Disponibilidad (transporte Particular)", "Modificar velocidad maxima (transporte Particular)", "Modificar Disponibilidad (transporte Mercancia)", "Modificar Permiso (transporte Mercancia)", "Salir"};
        String opcion;

        do
        {
            opcion = menu(principal);

            try
            {
                switch(opcion)
                {
                    case "1":   VehiculosGestor.consultarVeehiculos();
                        break;
                    case "2":   {
                                    int capacidad = Integer.parseInt(entrada("Ingresa la capacidad de asientos"));
                                    float precio = Float.parseFloat(entrada("Ingresa el precio del vehiculo"));
                                    boolean disponible = entrada("Esta disponible? (1.Si/2.No)").equals("1");
                                    String placa = entrada("Ingresa la placa");
                                    String marca = entrada("Ingresa la marca");
                                    int parados = Integer.parseInt(entrada("Ingresa la cantidad de personas que pueden ir paradas"));
                                    VehiculosGestor.registrarTransportePersonal(capacidad, precio, disponible, placa, marca, parados);
                                }
                        break;
                    case "3":   {
                                    int capacidad = Integer.parseInt(entrada("Ingresa la capacidad de asientos"));
                                    float precio = Float.parseFloat(entrada("Ingresa el precio del vehiculo"));
                                    boolean disponible = entrada("Esta disponible? (1.Si/2.No)").equals("1");
                                    String placa = entrada("Ingresa la placa");
                                    String marca = entrada("Ingresa la marca");
                                    int velMax = Integer.parseInt(entrada("Ingresa la velocidad maxima"));
                                    VehiculosGestor.registrarTransporteParticular(capacidad, precio, disponible, placa, marca, velMax);
                                }
                        break;
                    case "4":   {
                                    int capacidad = Integer.parseInt(entrada("Ingresa la capacidad de carga"));
                                    float precio = Float.parseFloat(entrada("Ingresa el precio del vehiculo"));
                                    boolean disponible = entrada("Esta disponible? (1.Si/2.No)").equals("1");
                                    String placa = entrada("Ingresa la placa");
                                    String marca = entrada("Ingresa la marca");
                                    boolean permiso = entrada("Tiene permisos para cruzar la frontera? (1.Si/2.No)").equals("1");
                                    VehiculosGestor.registrarTransporteMercancia(capacidad, precio, disponible, placa, marca, permiso);
                                }
                        break;
                    case "5":   {
                                    String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                    VehiculosGestor.modificarTransportePersonalDisponible(placa);
                                }
                        break;
                    case "6":   {
                                    String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                    VehiculosGestor.modificarTransporteParticularDisponible(placa);
                                }
                        break;
                    case "7":   {
                                    String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                    int velocidad = Integer.parseInt(entrada("Ingresa la nueva velocidad maxima"));
                                    VehiculosGestor.modificarTransporteParticularVelMax(placa, velocidad);
                                }
                        break;
                    case "8":   {
                                    String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                    VehiculosGestor.modificarTransporteMercanciaDisponible(placa);
                                }
                        break;
                    case "9":   {
                                    String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                    VehiculosGestor.modificarTransporteMercanciaPermisos(placa);
                                }
                        break;
                    case "10":  System.out.println("Regresando...");
                        break;
                    default:    System.out.println("Opcion equivocada");
                        break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Dato invalido, intenta de nuevo");
            }

        }while(!opcion.equals("10"));
    }

    public static void sucursales()
    {
        String[] principal = {"Sucursales", "Consultar Sucursales", "Consultar Sucursal", "Consultar ganancias", "Ingresar Sucursal", "Modificar Ganancias", "Modificar metros cuadrados", "Modificar empleados", "Salir"};
        String opcion;

        do
        {
            opcion = menu(principal);

            try
            {
                switch(opcion)
                {
                    case "1":   SucursalesGestor.consultarSucursales();
                        break;
                    case "2":   {
                                    String zona = entrada("Ingresa la zona de la sucursal");
                                    SucursalesGestor.consultarSucursale(zona);
                                }
                        break;
                    case "3":   SucursalesGestor.consultarGanancias();
                        break;
                    case "4":   {
                                    String zona = entrada("Ingresa la zona de la sucursal");
                                    int cantidadEmpleados = Integer.parseInt(entrada("Ingresa la cantidad de trabajadores"));
                                    float tamLocal = Float.parseFloat(entrada("Ingresa el tamaño del local (metros cuadrados)"));
                                    float ingresos = Float.parseFloat(entrada("Ingresa las ganancias del local"));
                                    SucursalesGestor.ingresarSucursal(zona, cantidadEmpleados, tamLocal, ingresos);
                                }
                        break;
                    case "5":   {
                                    String zona = entrada("Ingresa la zona de la sucursal");
                                    float ingresos = Float.parseFloat(entrada("Ingresa las ganancias del local"));
                                    SucursalesGestor.modificarGanancias(zona, ingresos);
                                }
                        break;
                    case "6":   {
                                    String zona = entrada("Ingresa la zona de la sucursal");
                                    int m2 = Integer.parseInt(entrada("Ingresa los metros cuadrados a modificar (negativos para derrumbar)"));
                                    SucursalesGestor.modificarM2(zona, m2);
                                }
                        break;
                    case "7":   {
                                    String zona = entrada("Ingresa la zona de la sucursal");
                                    int empleados = Integer.parseInt(entrada("Ingresa la cantidad de trabajadores nuevos (negativos para despedir)"));
                                    SucursalesGestor.modificarEmpleados(zona, empleados);
                                }
                        break;
                    case "8":   System.out.println("Regresando...");
                        break;
                    default:    System.out.println("Opcion equivocada");
                        break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Dato invalido, intenta de nuevo");
            }

        }while(!opcion.equals("8"));
    }

    public static void especias()
    {
        String[] principal = {"ESPECIAS", "Consultar Especias", "Consultar Ganancias", "Consultar Ventas", "Modificar especias", "Ingresar Venta", "Eliminar venta", "Salir"};
        String opcion;

        do
        {
            opcion = menu(principal);

            try
            {
                switch(opcion)
                {
                    case "1":   EspeciasGestor.consultarEspecias();
                        break;
                    case "2":   EspeciasGestor.consultarGanancias();
                        break;
                    case "3":   EspeciasGestor.consultarVentas();
                        break;
                    case "4":   {
                                    int peso = Integer.parseInt(entrada("Ingresa la cantidad de especias a aumentar (negativo si disminuye) en Kg"));
                                    EspeciasGestor.modificarEspecias(peso);
                                }
                        break;
                    case "5":   {
                                    LocalDate fecha = pedirFecha();
                                    float ganancias = Float.parseFloat(entrada("Ingresa las ganancias de la venta"));
                                    int peso = Integer.parseInt(entrada("Ingresa el peso de las especias vendidas (Kg)"));
                                    EspeciasGestor.ingresarVenta(fecha, ganancias, peso);
                                }
                        break;
                    case "6":   {
                                    LocalDate fecha = pedirFecha();
                                    EspeciasGestor.elminarVenta(fecha);
                                }
                        break;
                    case "7":   System.out.println("Regresando...");
                        break;
                    default:    System.out.println("Opcion equivocada");
                        break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Dato invalido, intenta de nuevo");
            }

        }while(!opcion.equals("7"));
    }

    public static LocalDate pedirFecha()
    {
        return LocalDate.parse(entrada("Ingresa la fecha en formato YYYY/MM/DD").replace("/", "-"));
    }

    public static String menu(String[] opciones)
    {
        System.out.println("\n\t" + opciones[0]);

        for(int i = 1; i < opciones.length; i++)
            System.out.println(i + ". " + opciones[i]);

        return entrada("\tIngresa la opcion elegida");
    }

    public static String entrada(String mensaje)
    {
        System.out.print(mensaje + ": ");

        return teclado.nextLine().trim();
    }
}
