package com.techlab.articulo;
import java.util.ArrayList;
import java.util.Scanner;
import com.techlab.articulos.model.*;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Scanner scanner= new Scanner(System.in);

         ArrayList<Articulo>lista=new ArrayList<>();

        int opcion ;

        do{
            System.out.println("\nSistema de gestion:\n");
            System.out.println("\nSeleccione una opcion");
            System.out.println("\n1- Ingrese un Articulo ");
            System.out.println("\n2- Consultar Articulos");
            System.out.println("\n3- Consultar un Articulo");
            System.out.println("\n4- Modificar un Articulo");
            System.out.println("\n5- Eliminar un Articulo");
            System.out.println("\n0- Salir\n");

            opcion=leerEntero(scanner, "ingrese una opcion\n");

            switch (opcion) {
                case 1:
                   
                    ingresarArticulo(scanner, lista);
                    break;
                case 2:
                    System.out.println("Usted va Consultar Articulos");
                    break;
                case 3:
                    System.out.println("Usted va Consultar un Articulo");
                    break;
                case 4:
                    System.out.println("Usted va modificar un Articulo");
                    break;
                case 5:
                    System.out.println("Usted va Eliminar un Articulo");
                    break;

                    case 0:
                    System.out.println("Saliendo");
                    break;
            
                default:
                   
                    System.out.println("Opcion no valida");
                    break;
            }

        }
        
        
        while(opcion!=0);

        scanner.close();
    }



    public static int leerEntero (Scanner eScanner, String mensaje){

        while (true) {

            try {
            System.out.print(mensaje);
            return Integer.parseInt(eScanner.nextLine());
            } catch (Exception e) {
                System.out.print("Debe ingresar un numero valido ");
            }
           
            
        }

    }



    public static String leerTextoNoVacio(Scanner eScanner, String mensaje){

        while (true) {
            System.out.print(mensaje);
            String texto=eScanner.nextLine();

            if(!texto.trim().isEmpty()){

                return texto.trim();
            }
            else {
                System.out.println("Error: el texto no puede estar vacio");
            }
            
        }


    } 


    public static boolean existeArticulo (ArrayList<String> lista, String texto){

        for (String articoLista : lista) {

            if(articoLista.equalsIgnoreCase(texto.trim())){
                return true;
            }
           
        }
        return false;

    }

    public static Articulo buscarArticuloPorCodigo(ArrayList<Articulo> lista, int codigo){

       for (Articulo articulo : lista) {
        
        if(articulo.getCodigo()== codigo){
            return articulo;
        }
       }
       return null;
    }




public static double leerDoubleNegativo(Scanner sScanner, String mensaje){
 
   
    double precio;
   
    do{ 
    System.out.println(mensaje);
    precio = Double.parseDouble(sScanner.nextLine());

    if( precio < 0){

        System.out.println("Error: el valor no puede ser negativo");
    }

    } while (precio <0);
    
    return precio;


}


    public static void ingresarArticulo(Scanner eScanner, ArrayList<Articulo>listaArticulos){
        System.out.println("ingrese un articulo\n");
        

    int codigo = leerEntero(eScanner,  "Ingrese codigo");

    if (buscarArticuloPorCodigo(listaArticulos, codigo)!=null){
        System.out.println("Error ya existe el articulo ingresado con ese codigo");
        return;
    }


    String nombre= leerTextoNoVacio(eScanner, "Ingrese el nombre del articulo");
    double precio= leerDoubleNegativo(eScanner, "Ingresa el precio");

    Articulo articulo= new Articulo(codigo, nombre,precio);

    listaArticulos.add(articulo);

    System.out.println("agregar");
        
    }

   
}
