package sucursales;

import sucursales.DerrumbarException;
import sucursales.DespedirException;
import java.io.Serializable;

class Sucursal implements Serializable
{
    private String zona;
    private int cantidadEmpleados;
    private float tamLocal;
    private float ingresos;

    Sucursal(String zona, int cantidadEmpleados, float tamLocal, float ingresos)
    {
        this.zona = zona;
        this.cantidadEmpleados = cantidadEmpleados;
        this.tamLocal = tamLocal;
        this.ingresos = ingresos;
    }

    void contratar(int novatos)
    {
        cantidadEmpleados += novatos;
    }

    void despedir(int despedidos)
    {
        try
        {
            if(cantidadEmpleados > despedidos)
                cantidadEmpleados -= despedidos;
            else
                throw new DespedirException("No puedes despedir a tantos");

        }
        catch(DespedirException e)
        {
            System.out.println(e.getMessage());
        }
    }

    void expandirse(float m2)
    {
        tamLocal += m2;
    }

    void derrumbar(float m2)
    {
        try
        {
            if(tamLocal - m2 > 50)
                tamLocal -= m2;
            else
                throw new DerrumbarException("No puedes derrumbar todo el local");

        }
        catch(DerrumbarException e)
        {
            System.out.println(e.getMessage());
        }
    }

    void setIngresos(float ingresos)
    {
        this.ingresos = ingresos;
    }

    float getIngresos()
    {
        return ingresos;
    }

    String getZona()
    {
        return zona;
    }

    @Override
    public String toString()
    {
        return "\nSucursal: " + zona +
               "\nNum. empleados: " + cantidadEmpleados +
               "\nTamaño del local: " + tamLocal +
               "\ningresos: " + ingresos;
    }
}