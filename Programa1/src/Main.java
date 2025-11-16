import java.util.Scanner;


public static void main(String[] args) {
    Scanner x = new Scanner(System.in);
    int a, b, c;
    double d;
    String z;
    System.out.println("Introduce el primer número:");
    a = x.nextInt();
    System.out.println("Introduce el segundo número:");
    b = x.nextInt();
    System.out.println("Introduce la operación (+, -, *, /):");
    z = x.next();

    if (z.equals("+")) {//Si se escoge la opcion + el programa ejecutara la operación de suma.
        c = a + b;
        System.out.println("Resultado: " + c);
    } else if (z.equals("-")) {//Si se escoge la opcion - el programa ejecutara la operación de resta
        c = a - b;
        System.out.println("Resultado: " + c);
    } else if (z.equals("*")) { //Si se escoge la opcion * el programa ejecutara la operación de multiplicación.
        c = a * b;
        System.out.println("Resultado: " + c);
    } else if (z.equals("/")) { //Si se escoge la opcion / el programa ejecutara la operación de división.
        d = (double) a / b;
        System.out.println("Resultado: " + d);
    } else { //Todo lo demás sera denegado
        System.out.println("Operación no válida.");


    }
}

