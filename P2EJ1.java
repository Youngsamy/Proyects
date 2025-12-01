package Todonuevo.TEMA3.TRABAJOP2;
import java.util.Scanner;
public class P2EJ1 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in); 
int _1230;
do{
    //Menú
    System.out.println("|-------------------------------|");  
    System.out.println("|    Programa Matematico        |");
    System.out.println("|1-Cuenta Pares e Impares       |");
    System.out.println("|2-Estadistica de mayor a menor |");
    System.out.println("|3-Sucesion de Fibonacci        |");
    System.out.println("|0-salir                        |");
    System.out.println("|Elige una Opcion               |");
    System.out.println("|-------------------------------|");    
    
    _1230 = sc.nextInt();


    switch (_1230) {
        case 1:
            System.out.println("\n1-Cuenta Pares e Impares");
            int numero;
                do{
                    System.out.println("introduce un numero Entero y que sea positivo");
                    numero = sc.nextInt();
                
                    if (numero <0){
                        System.out.println("El numero no puede ser menor a 0  ");
                    }
                }
                 while (numero <= 0);
                if (numero == 0){
                        System.out.println("El numero 0 tiene-1 cifra");
                        System.out.println("Cifra pares-1");
                        System.out.println("Cifras impares-0");    
                    }
                    else {
                        int ciftotales = 0;
                        int cifpares = 0;
                        int cifsimpares = 0;
                        int numero2 = numero;
                        
                        while (numero2 >0){
                            int cifra = numero2 %10;
                            ciftotales++;

                            if (cifra %2 ==0){
                                cifpares++;
                            }
                            else{
                                cifsimpares++;
                            }
                            numero2 = numero2 / 10; 
                        }
                        System.out.println("El numero " + numero + " tiene " + ciftotales + " cifras totales.");
                        System.out.println("Cifras pares- " + cifpares);
                        System.out.println("Cifras impares- " + cifsimpares);
                    } break;
        
        
        
        
        
        case 2:
            System.out.println("2-Estadistica de mayor a menor");
            int cuanto;

            do{
                System.out.println("indique la cxantidad de numeros a introducir ");
                cuanto = sc.nextInt();
                if (cuanto <=0 ){
                    System.out.println("error debes poner al menos 1 numero");
                }
            }
            while (cuanto <=0);

            double mayor = 0;
            double menor = 0;
            double suma =0;

            for (int x = 1; x<= cuanto; x++ ){
                System.out.println("introduce un numero" + x + ":");
                double numactu = sc.nextDouble();
                suma = suma + numactu;
                if (x==1){
                    mayor = numactu;
                    menor = numactu;
                }
                else{
                    if (numactu > mayor){
                        mayor = numactu;
                    }
                    if (numactu < menor){
                        menor = numactu;
                    }
                }
            }
            
            double media = suma / cuanto;
            
                System.out.println("El número mayor es: " + mayor);
                System.out.println("El número menor es: " + menor);
                System.out.println("La media aritmética es: " + media);
                break;
        case 3:
            System.out.println("3-Sucesion de Fibonacci");
            
            long num1;
            long num2;
            int muestra;
            System.out.println(" Introduce el primer numero");
            num1 = sc.nextLong();
            System.out.println(" Introduce el segundo numero");
            num2 = sc.nextLong();

            do{
                System.out.println("¿numeros a mostrar? ");
                muestra = sc.nextInt();
                if (muestra <= 0){
                    System.out.println("error, debes poner al menos un numero");
                }
            }while (muestra <=0);
            System.out.println("La sucesion es: ");
            if (muestra == 1){
                System.out.println(num1);
            }
            else if (muestra ==2){
                System.out.println(num1+" "+num2);
            }
            else{
                System.out.print(num1+" "+num2);
                for (int x=3;x<= muestra;x++){
                    long siguiente = num1 + num2;
                    System.out.print(" "+ siguiente);
                    num1 = num2;
                    num2 = siguiente;
                    }
                }
            
                System.out.println();
                break;

        case 0:
        System.out.println("Cerrando...");
                break;
        default:
            System.out.println("Error elige una con los numeros una de las 3 opciones y usa 0 para salir");
                break;
        }    
        if (_1230 !=0){
            System.out.println("\nPulsa enter para volver al menu");
        }


    
        } while (_1230 != 0);
    sc.close();
    }
}











