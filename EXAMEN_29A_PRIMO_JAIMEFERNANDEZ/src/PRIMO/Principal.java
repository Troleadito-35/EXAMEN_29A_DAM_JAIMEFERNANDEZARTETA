package PRIMO;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Buenos días Ceinmark, soy Jaime");
        System.out.print("Introduce un número para averiguar si es primo o no: ");
        int numero = sc.nextInt();
        boolean esPrimo = true;
        String divisores = "";
        
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisores += i + (i == numero ? "" : ", ");
                if (i != 1 && i != numero) esPrimo = false;
            }
        }
        
        if (esPrimo && numero > 1) {
            System.out.println("El número es primo");
        } else {
            System.out.println("El número no es primo");
        }
        System.out.println("Los divisores del " + numero + " son: " + divisores);
    }
}