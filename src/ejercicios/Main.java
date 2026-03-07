package ejercicios;

import java.util.Scanner;

public class Main {
	
	static Scanner sc= new Scanner(System.in);
	 public static void main(String[] args) {
		 
		 int opcion = 0;

         while (opcion != 6) {
        	 System.out.println("\n===== MENÚ PRINCIPAL =====");
             System.out.println(" tabla de multiplicar");
             System.out.println(" 2. Numeros primos ");
             System.out.println(" Parte 3 – Uso de switch. ");
             System.out.println(" Parte 4 – Análisis Numérico. ");
             System.out.println(" Parte 5 – Patrones y Transformaciones. ");
             System.out.println(" 6. SALIR ");
             System.out.print("Seleccione una opción: ");
             
             try {
                 opcion = sc.nextInt();

                 switch (opcion) {
                     case 1:
                    	 tablademultiplicar();
                         break;
                     case 2:
                    	 numerosPrimos();
                         break;
                     case 3:
 
                    	 ;
                         break;
                     case 4:

                     	;
                         break;
                     case 5:
    
                     	;
                     case 6:
                    	 
                     ;
                     break;
                     default:
                         System.out.println("Opción inválida.");
                 }
             
                 } catch (Exception e) {
                     System.out.println("Debe ingresar un número válido.");
                     sc.nextLine(); 
                 }
             }
         }

	 
    public static int leerEntero(String mensaje) {

        int numero = 0;

        while (true) {
            try {

            		
                System.out.print(mensaje);
                numero = sc.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                sc.nextLine(); 
            }
        }

        return numero;
    }
	 
	 public static void tablademultiplicar() {
		 int numero = leerEntero("ingrese numero del 1 al 12: ");
		 tabla(numero);
	 }	 
	    public static void  tabla(int numero) {
	        while( numero<=12 && numero>=1) {
	    	System.out.println("Tabla del "+ numero +" :");
	    	for ( int i=1; i<=10 ; i++) {
	    		 System.out.println(numero + " x " + i + " = " + (numero * i));
	    		}
	    	}
	    }
	    
	    
	    public static boolean esPrimo(int numero) {

	        if (numero <= 1) {
	            return false;
	        }

	        for (int i = 2; i <= Math.sqrt(numero); i++) {
	            if (numero % i == 0) {
	                return false;
	            }
	        }

	        return true;
	    }
	    
	    public static void numerosPrimos() {
	    	int numero = leerEntero("ingresar numero entero ");
	    	esPrimo(numero);
	    	if (esPrimo(numero)==true) {
	    		System.out.println(" El numero  : "+ numero +" Es primo");
	    	}else {
	    		System.out.println(" El numero  : "+ numero +" No es  primo");
	    	}
	    }
	    
	    
}
