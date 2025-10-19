import java.util.Scanner;
import java.util.Random;
public class ProyectoMenu {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("----Menú----");
            System.out.println("1.Calculo de IVA");
            System.out.println("2.Mostrar números pares");
            System.out.println("3.Generar numero aleatorio");
            System.out.println("0.Salir");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.next();
                opcion = -1;
                continue;
            }
            switch (opcion) {
                case 1:
                    System.out.println("Precio sin IVA");
                    double precio = scanner.nextDouble();
                    System.out.println("---Selecciona el tipo de IVA---");
                    System.out.println("1.IVA al 4%");
                    System.out.println("2.IVA al 10%");
                    System.out.println("3.IVA al 21%");
                    int opcion2 = scanner.nextInt();
                    switch (opcion2) {
                        case 1:
                            double iva1=(precio*0.04);
                            System.out.printf("Precio Total: " + "%.2f ", (precio+iva1));
                            break;
                        case 2:
                            double iva2=(precio*0.1);
                            System.out.printf("Precio Total: " + "%.2f ", (precio+iva2));
                            break;
                        case 3:
                            double iva3=(precio*0.21);
                            System.out.printf("Precio Total: " + "%.2f ", (precio+iva3));
                            break;
                    }
                    break;

                case 2:
                    System.out.println("Introduce el primer número para calcular los pares");
                    int n1 = scanner.nextInt();
                    System.out.println("Introduce el segundo número");
                    int n2 = scanner.nextInt();
                    System.out.println("Estos serian los numero pares:");
                    for (int i = n1; i <= n2; i++) {
                        if (i%2==0){
                            System.out.print(i+", ");
                        }
                    }
                    break;
                case 3:
                    System.out.println("--- NÚMERO ALEATORIO ---");
                    Random random = new Random();
                    // Genera un número entre 0 (incluido) y 100 (excluido), luego suma 1 para que sea entre 1 y 100
                    int numeroAleatorio = random.nextInt(100) + 1;
                    System.out.println("🎲 El número aleatorio generado (1-100) es: " + numeroAleatorio);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");


            }
        }while (opcion != 0);
    }
}