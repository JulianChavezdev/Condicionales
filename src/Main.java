import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ejercicio10();
    }

    public static void ejercicio1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una nota: ");
        double nota = sc.nextDouble();
        if (nota >= 9) {
            System.out.println("Sobresaliente");
        } else if (nota >= 7) {
            System.out.println("Notable");
        } else if (nota > 5) {
            System.out.println("Bien");
        } else if (nota == 5) {
            System.out.println("Suficiente");
        } else {
            System.out.println("Insuficiente");
        }
    }

    public static void ejercicio2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        double n1 = sc.nextDouble();
        System.out.println("Introduce otro número: ");
        double n2 = sc.nextDouble();
        System.out.println("Introduce un símbolo: ");
        String simbolo = sc.next();
        if (simbolo.equals("+")) {
            System.out.println(n1 + n2);
        } else if (simbolo.equals("-")) {
            System.out.println(n1 - n2);
        } else if (simbolo.equals("*")) {
            System.out.println(n1 * n2);
        } else if (simbolo.equals("/")) {
            System.out.println(n1 / n2);
        }
    }

    public static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        double n1 = sc.nextDouble();
        System.out.println("Introduce otro número: ");
        double n2 = sc.nextDouble();
        System.out.println("Introduce otro número: ");
        double n3 = sc.nextDouble();
        if (n1 >= n2 && n1 >= n3) {
            System.out.println("El número mayor es " + n1);
        } else if (n2 >= n1 && n2 >= n3) {
            System.out.println("El número mayor es " + n2);
        } else {
            System.out.println("El número mayor es " + n3);
        }
    }

    public static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tres lados: ");
        double lado1 = sc.nextDouble();
        double lado2 = sc.nextDouble();
        double lado3 = sc.nextDouble();
        if (lado1 == lado2 && lado1 == lado3) {
            System.out.println("El triángulo es equilátero");
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            System.out.println("El triángulo es isósceles");
        } else {
            System.out.println("El triángulo es escaleno");
        }
    }

    public static void ejercicio5() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        double numero = sc.nextDouble();
        if (numero >= 100 && numero <= 200) {
            System.out.println("El número está en el rango");
        } else {
            System.out.println("El número no está en el rango");
        }
    }

    public static void ejercicio6() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un valor en metros: ");
        double metros = sc.nextDouble();
        System.out.println("Introduce otra unidad: ");
        String unidad = sc.next();
        switch (unidad) {
            case "km":
                System.out.println(metros / 1000);
                break;
            case "cm":
                System.out.println(metros * 100);
                break;
            case "mm":
                System.out.println(metros * 1000);
                break;
        }
    }

    public static void ejercicio7() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una edad: ");
        int edad = sc.nextInt();
        System.out.println("Introduce si es fin de semana: ");
        boolean finSemana = sc.nextBoolean();
        double precio;
        if (edad < 12) {
            precio = 5;
        } else if (edad < 18) {
            precio = 7;
        } else {
            precio = 10;
        }
        if (finSemana) {
            precio = precio + 2;
            // precio += 2;
        }
        System.out.println(precio);
    }

    public static void ejercicio8() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número de mes: ");
        int mes = sc.nextInt();
        switch (mes) {
            case 1:
                System.out.println("Enero");
                break;
            case 2:
                System.out.println("Febrero");
                break;
            case 3:
                System.out.println("Marzo");
                break;
            case 4:
                System.out.println("Abril");
                break;
            case 5:
                System.out.println("Mayo");
                break;
            case 6:
                System.out.println("Junio");
                break;
            case 7:
                System.out.println("Julio");
                break;
            case 8:
                System.out.println("Agosto");
                break;
            case 9:
                System.out.println("Septiembre");
                break;
            case 10:
                System.out.println("Octubre");
                break;
            case 11:
                System.out.println("Noviembre");
                break;
            case 12:
                System.out.println("Diciembre");
                break;
            default:
                System.out.println("Otra cosa");
        }
    }

    public static void ejercicio9() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        int numero = sc.nextInt();
        if (numero % 3 == 0) {
            System.out.println("Múltiplo de 3");
        }
        if (numero % 5 == 0) {
            System.out.println("Múltiplo de 5");
        }
        if (numero % 7 == 0) {
            System.out.println("Múltiplo de 7");
        }
    }

    public static void ejercicio10() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una temperatura: ");
        double temperatura = sc.nextDouble();
        if (temperatura < 10) {
            System.out.println("Hace frío");
        } else if (temperatura < 30) {
            System.out.println("Es templado");
        } else {
            System.out.println("Hace calor");
        }
    }
}