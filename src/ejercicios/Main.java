package ejercicios;

import java.util.Scanner;

public class Main {
	
	static Scanner sc= new Scanner(System.in);
	 public static void main(String[] args) {
		 
		 int opcion = 0;

         while (opcion != 5) {
        	 System.out.println("\n===== MENÚ PRINCIPAL =====");
             System.out.println(" 1.Tabla de multiplicar");
             System.out.println(" 2. Numeros primos ");
             System.out.println(" 3. Nombre  a Correo");
             System.out.println(" 4.	Nombre a Usuario");
             System.out.println(" 5. SALIR ");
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
                    	 ingresoNombre();
                    	 ;
                         break;
                     case 4:
                    	 nombreUsuario();
                     	;
                         break;
                     case 5:
    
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

	 
    public static int leerTabla(String mensaje) {

        int numero = 0;

        while (true) {
            try {

            		
                System.out.print(mensaje);
                numero = sc.nextInt();
                if (numero<=12 && numero>=1 ) {
                break;  }
            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
                sc.nextLine(); 
            }
        }

        return numero;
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
    
    
    // tabla condicion 1 a 12
    
	 public static void tablademultiplicar() {
		 int numero = leerTabla("ingrese numero del 1 al 12: ");
		 tabla(numero);
	 }	 
	    public static void  tabla(int numero) {
	    	System.out.println("Tabla del "+ numero +" :");
	    	for ( int i=1; i<=10 ; i++) {
	    		 System.out.println(numero + " x " + i + " = " + (numero * i));
	    		}

	    }
	    // numero primos 
	    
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
	    
	    public static void ingresoNombre() {
	    	String nombre, apellido;
	    	System.out.println("ingrese su Nombre : ");
	    	nombre  =sc.next();
	    	System.out.println("ingrese su apellido : ");
	    	apellido  =sc.next();
	    	nombreCorreo(nombre, apellido);
	    }
	    
	    public static void nombreCorreo(String apellido, String nombre) {
	    	apellido = apellido.toLowerCase();
	    	nombre = nombre.toLowerCase();
	    	System.out.println(nombre+apellido+"@umg.edu.gt");
	    	
	    	
	    }
	    
	    public static void nombreUsuario() {
	    	String nombre, apellido;
	    	System.out.println("ingrese su Nombre : ");
	    	nombre  =sc.next();
	    	System.out.println("ingrese su apellido : ");
	    	apellido  =sc.next();
	    	usuarioNombre(nombre, apellido);
	    }
	    
	    public static void usuarioNombre(String apellido, String nombre) {
	    	apellido = apellido.toLowerCase();
	    	nombre = nombre.toLowerCase();
	    	char Ini = nombre.charAt(0);
	    	
	    	System.out.println(Ini+apellido+" este es su usuario");
	    	
	    	
	    }
	    
	    
	    
}
