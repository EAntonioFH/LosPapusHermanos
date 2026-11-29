import java.util.Scanner;

public class Menu
{
    
    public static int menu(String[] opciones)
    {
        System.out.println("\n\t" + opciones[0]);

        for(int i = 1; i < opciones.length; i++)
            System.out.println(i + ". " + opciones[i]);

        return Integer.parseInt(ingresar("\tIngresa la opcion elegida"));
    }

    public static String ingresar(String mensaje)
    {
        Scanner entrada = new Scanner(System.in);

        System.out.print(mensaje + ": ");

        return entrada.nextLine();
    }
}