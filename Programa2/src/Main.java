import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // La variable x genera un numero aleatorio del 1 al 10.
        int x = (int)(Math.random() * 10 + 1);
        int y = 0;

        System.out.println("ADIVINA EL NUMERO DEL 1 AL 10");


        while (y != x) { //El bucle acaba cuando la variable y sea igual a la variable x.
            System.out.print("Introduce tu número: ");
            y = s.nextInt();

            if (y == x) { // Si el numero es igual al de la maquina, ganas.
                System.out.println("Muy Bien! El número era " + x + ".");
            } else if (y > x) { // Si el numero es mayor al de la maquina te lo dice y pierdes.
                System.out.println("Demasiado alto. Intenta con un número menor.");
            } else {// Si el numero es menor al de la maquina te lo dice y pierdes.
                System.out.println("Demasiado bajo. Intenta con un número mayor.");
            }
        }


    }
}



