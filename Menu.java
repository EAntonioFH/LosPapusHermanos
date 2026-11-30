import java.util.Scanner;

import almacen.AlmacenGestor;
import especias.EspeciasGestor;
import sucursales.SucursalesGestor;
import vehiculos.VehiculosGestor;

public class Menu
{
    public static void main(Strnig[] args)
    {
        String[] principal = {"Los pollos hermanos", "Administrar Almacenes", "Administrar vehiculos", "Administrar sucursales", "Salir"};
        String opcion;

        do
        {
            opcion = menu();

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

        }while(opcion.equals("4"));

    }

    public static void almacenes()
    {
        String[] principal = {"Almacenes", "Consultar Almacenes", "Consultar Articulos", "Modificar peso Articulo", "Modificar Descripcion Articulo", "Ingresar Articulo", "Ingresar articulo a Almacen", "Modificar cantidad Articulos", "Salir"};
        String opcion;

        do
        {
            opcion = menu();

            switch(opcion)
            {
                case "1":       AlmacenGestor.consultarAlmacenes();
                    break;
                case "2":       AlmacenGestor.consultarArticulos();
                    break;
                case "3":       String articulo = entrada("Ingresa el articulo a modificar");
                                String peso = entrada("Ingresa el nuevo peso");
                                AlmacenGestor.modificarArticuloPeso(articulo, peso);
                    break;
                case "4":       String articulo = entrada("Ingresa el articulo a modificar");
                                String descripcion = entrada("Ingresa la nueva descripcion");
                                AlmacenGestor.modificarArticuloDescripcion(articulo, peso);
                    break;
                case "5":       String bodega = entrada("Ingresa el nombre del almacen");
                                String producto = entrada("Ingresa el articulo a ingresar");
                                AlmacenGestor.ingresarArticuloAlmacen(producto,bodega);
                    break;
                case "6":       String bodega = entrada("Ingresa el nombre del almacen");
                                String producto = entrada("Ingresa el articulo a modificar");
                                int cantidad = Integer.parseInt(entrada("Ingresar la cantidad que se le modifica al almacen"));
                                AlmacenGestor.ingresarArticuloAlmacen(bodega, producto, cantidad);
                    break;
                case "7":       ArticulosDatos.obtenerRegistro().vaciarProductos();
                                AlmacenDatos.obtenerRegistro().vaciarAlmacenes();
                    break;
                default:        System.out.println("Opcion equivocada");
                    break;
            }

        }while(opcion.equals("7"));
    }

    public static void vehiculos()
    {
        String[] principal = {"Vehiculos", "Consultar vehiculos", "Registrar transporte trabajadores", "Registrar transporte Particular", "Registrar transporte Mercancia", "Modificar Disponibilidad (transporte trabajadores)", "Modificar Disponibilidad (transporte Particular)", "Modificar velocidad maxima (transporte Particular)", "Modificar Disponibilidad (transporte Mercancia)", "Modificar Permiso (transporte Mercancia)", "Salir"};
        String opcion;

        do
        {
            opcion = menu();

            switch(opcion)
            {
                case "1":       VehiculosGestor.consultarVeehiculos();
                    break;
                case "2":       int capacidad = Integer.parseInt(entrada("Ingresa la capacidad del asientos"));
                                float precio = Float.parseFloat(entrada("Ingresa el precio de vehiculo"));
                                boolean disponible = entrada("Esta disponible? (1.Si/2.no)") == "1";
                                String placa = entrada("Ingresa la placa");
                                String marca = entrada("Ingresa la placa");
                                int parados = Integer.parseInt(entrada("Ingresa la cantidad de pesronas que pueden ir paradas"));
                                VehiculosGestor.registrarTransportePersonal(capacidad, precio, disponible, placa, marca, parados);
                    break;
                case "3":       int capacidad = Integer.parseInt(entrada("Ingresa la capacidad del asientos"));
                                float precio = Float.parseFloat(entrada("Ingresa el precio de vehiculo"));
                                boolean disponible = entrada("Esta disponible? (1.Si/2.no)") == "1";
                                String placa = entrada("Ingresa la placa");
                                String marca = entrada("Ingresa la placa");
                                int velMax = Integer.parseInt(entrada("Ingresa la velocidad maxima"));
                                VehiculosGestor.registrarTransporteParticular(capacidad, precio, disponible, placa, marca, velMax);
                    break;
                case "4":       int capacidad = Integer.parseInt(entrada("Ingresa la capacidad del asientos"));
                                float precio = Float.parseFloat(entrada("Ingresa el precio de vehiculo"));
                                boolean disponible = entrada("Esta disponible? (1.Si/2.no)") == "1";
                                String placa = entrada("Ingresa la placa");
                                String marca = entrada("Ingresa la placa");
                                boolean permiso = entrada("Tiene permisos para cruzar la frontera? (1.Si/2.No)") == "1";
                                VehiculosGestor.registrarTransporteMercancia(capacidad, precio, disponible, placa, marca, permiso);
                    break;
                case "5":       String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                AlmacenGestor.modificarTransportePersonalDisponible(placa);
                    break;
                case "6":       String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                AlmacenGestor.modificarTransporteParticularDisponible(placa);
                    break;
                case "8":       String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                int velocidad = Integer.parseInt(entrada("Ingresa la nueva velocidad maxima"));
                                AlmacenGestor.modificarTransporteParticularVelMax(placa, velocidad);
                    break;
                case "9":       String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                AlmacenGestor.modificarTransporteMercanciaDisponible(placa);
                    break;
                case "10":       String placa = entrada("Ingresa la placa del vehiculo a modificar");
                                AlmacenGestor.modificarTransporteMercanciaPermisos(placa);
                    break;
                case "11":      VehiculosDatos.vaciarVehiculos();
                default:        System.out.println("Opcion equivocada");
                    break;
            }

        }while(opcion.equals("11"));
    }

    public static void sucursales()
    {
        String[] principal = {"Sucursales", "Consultar Sucursales", "Consultar Sucursal", "Consultar ganancias", "Ingresar Sucursal", "Modificar Ganancias", "Modificar metros cuadrados", "Modificar empleados", "Salir"};
        String opcion;

        do
        {
            opcion = menu();

            switch(opcion)
            {
                case "1":       SucursalesGestor.consultarSucursales();
                    break;
                case "2":       String sucursal = entrada("ingresa la zona de la sucursal");
                                SucursalesGestor.consultarSucursale(sucursal);
                    break;
                case "3":       SucursalesGestor.consultarGanancias();
                    break;
                case "4":       String zona = entrada("Ingresa la zona de la sucursal");
                                int cantidadEmpleados = Integer.parseInt(entrada("Ingresa la cantidad de trabajadores"));
                                float tamLocal = Float.parseFloat(entrada("Ingresa el tamaño del local (metros cuadrados)"));
                                float ingresos = Float.parseFloat(entrada("Ingresa las ganancias del local"));
                                SucursalesGestor.ingresarSucursal(zona, cantidadEmpleados, tamLocal, ingresos);
                    break;
                case "5":       String sucursal = entrada("ingresa la zona de la sucursal");
                                float ingresos = Float.parseFloat(entrada("Ingresa las ganancias del local"));
                                SucursalesGestor.modificarGanancias(sucursal, ingresos);
                    break;
                case "6":       String sucursal = entrada("ingresa la zona de la sucursal");
                                float tamLocal = Float.parseFloat(entrada("Ingresa el tamaño del local (metros cuadrados)"));
                                SucursalesGestor.modificarM2(sucursal, tamLocal);
                    break;
                case "7":       String sucursal = entrada("ingresa la zona de la sucursal");
                                int cantidadEmpleados = Integer.parseInt(entrada("Ingresa la cantidad de trabajadores nuevos (negativos para despedir)"));
                                SucursalesGestor.modificarEmpleados(sucursal, cantidadEmpleados);
                    break;
                case "8":       SucursalDatos.vaciarSucursales();
                    break;
                default:        System.out.println("Opcion equivocada");
                    break;
            }

        }while(opcion.equals("8"));
    }

    public static void especias()
    {
        String[] principal = {"ESPECIAS", "Consultar Especias", "Consultar Ganancias", "consultar Ventas", "Modificar especias", "Ingresar Venta", "Elminar venta", "Salir"};
        String opcion;

        do
        {
            opcion = menu();

            switch(opcion)
            {
                case "1":       EspeciasGestor.consultarEspecias();
                    break;
                case "2":       EspeciasGestor.consultarGanancias();
                    break;
                case "3":       EspeciasGestor.consultarVentas();
                    break;
                case "4":       int peso = Integer.parseInt(entrada("Ingresa la cnatida de especias a aumentar(negativo si disminuye) en Kg"));
                                EspeciasGestor.modificarEspecias(peso);
                    break;
                case "5":       String fecha = entrada("Ingresa la fecha en formato YYYY/MM/DD");
                                float ganancias = entrada("Ingresa las ganancias de la venta");
                                int peso = entrada("Ingresa el peso de las especias vendidas(Kg)");
                                EspeciasGestor.ingresarVenta(fecha, ganancias, peso);
                    break;
                case "6":       String fecha = entrada("Ingresa la fecha en formato YYYY/MM/DD");
                                EspeciasGestor.elminarVenta(fecha);
                    break;
                case "7":       ArticulosDatos.obtenerRegistro().vaciarProductos();
                                AlmacenDatos.obtenerRegistro().vaciarAlmacenes();
                    break;
                case "8":       VentasDatos.vaciarVentas();
                    break;
                default:        System.out.println("Opcion equivocada");
                    break;
            }

        }while(opcion.equals("8"));
    }


    public static String menu(String[] opciones)
    {
        System.out.println("\n\t" + opciones[0]);

        for(int i = 1; i < opciones.length; i++)
            System.out.println(i + ". " + opciones[i]);

        return ingresar("\tIngresa la opcion elegida");
    }

    public static String ingresar(String mensaje)
    {
        Scanner entrada = new Scanner(System.in);

        System.out.print(mensaje + ": ");

        return entrada.nextLine();
    }
}