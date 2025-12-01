package Todonuevo.TEMA4.trabajo3;

import java.util.Scanner;

public class P3EJ1 {

    ;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            menu();

            System.out.print("Introduce tu opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    opcionPrimos();
                    break;
                case 2:

                    opcionCuentaAtras();
                    break;
                case 3:

                    opcionSuma();
                    break;
                case 0:
                    System.out.println("Cerrando menu...Hasta la proxima...");
                    break;
                default:
                    System.out.println("ERROR_404...Elige una de las opciones del menu");
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }

    public static void menu() {
        System.out.println("\n\n|--------MENÚ PRINCIPAL--------------|");
        System.out.println("|     1 - PRIMOS                     |");
        System.out.println("|     2 - CUENTA ATRÁS (Sobrecarga)  |");
        System.out.println("|     3 - SUMA (Recursiva)           |");
        System.out.println("|     0 - Salir                      |");
        System.out.println("|------------------------------------|");
    }

    // ----------------------primos----------------------------------

    public static void opcionPrimos() {
        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Cuantos numeros mayor a 0 quieres mostrar?: ");
            num = sc.nextInt();
            if (num <= 0) {
                System.out.println("Error... El numero tiene que ser positivo");
            }
        } while (num <= 0);

        System.out.println("Los primeros " + num + " numeros primos son: ");

        int contadorPrimos = 0;
        int numeroActual = 2;

        while (contadorPrimos < num) {
            if (esPrimo(numeroActual)) {
                System.out.print(numeroActual + " ");
                contadorPrimos++;
            }
            numeroActual++;
        }
        System.out.println();
    }

    public static boolean esPrimo(int numero) {
        if (numero <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    // ----------------------cuenta atras----------------------------------
    public static void opcionCuentaAtras() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nCuenta atras con numero enteor");
        System.out.print("Introduce tu numero entero: ");
        int num1 = sc.nextInt();
        cuentaAtras(num1);

        System.out.println("\nCuenta atras con 2 numeros enteros");
        System.out.print("Introduce el primer N: ");
        int numA = sc.nextInt();
        System.out.print("Introduce el segundo N: ");
        int numB = sc.nextInt();
        cuentaAtras(numA, numB);

        System.out.println("\nCuenta atras con numero dedimal");
        System.out.print("Introduce un numero decimal usando la coma y no el punto: ");
        float numFloat = sc.nextFloat();
        cuentaAtras(numFloat);

        System.out.println();
    }

    public static void cuentaAtras(int fin) {
        for (int i = fin; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void cuentaAtras(int n1, int n2) {
        int mayor, menor;
        if (n1 > n2) {
            mayor = n1;
            menor = n2;
        } else {
            mayor = n2;
            menor = n1;
        }

        for (int x = mayor; x >= menor; x--) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void cuentaAtras(float fin) {
        float x = fin;
        while (x > -0.001f) {
            System.out.printf("%.1f ", x);
            x = x - 0.1f;
        }
        System.out.println();
    }

    // -------------------------recursiva-----------------------------------

    public static void opcionSuma() {
        Scanner sc = new Scanner(System.in);
        int nuum;

        do {
            System.out.print("Introduce un numero para la suma mayor a 0: ");
            nuum = sc.nextInt();
            if (nuum <= 0)
                System.out.println("Error...Tiene que ser mayo a 0");
        } while (nuum <= 0);

        int total = sumaRecursiva(nuum);

        System.out.print("Suma: ");
        for (int i = 1; i < nuum; i++) {
            System.out.print(i + "+");
        }
        System.out.println(nuum + "=" + total);
    }

    public static int sumaRecursiva(int nuum) {
        if (nuum == 1) {
            return 1;
        } else {
            return nuum + sumaRecursiva(nuum - 1);
        }
    }
}
