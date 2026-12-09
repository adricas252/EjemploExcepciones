import java.util.Scanner;

public class EjemploExcepciones {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numeroValido = 0;
        boolean lecturaCorrecta = false;

        while (!lecturaCorrecta) {
            System.out.print("Parte A - Introduce un número entero: ");
            String entrada = teclado.nextLine().trim();
            try {
                numeroValido = Integer.parseInt(entrada);
                lecturaCorrecta = true;
                System.out.println("Número válido introducido: " + numeroValido);
            } catch (NumberFormatException e) {
                System.out.println("Error: \"" + entrada + "\" no es un número entero válido. Inténtalo de nuevo.");
            } finally {
                System.out.println("Fin de la lectura");
            }
        }

        System.out.println();

        String[] elementos = {"Cero", "Uno", "Dos", "Tres", "Cuatro"};
        System.out.print("Parte B - Introduce un índice (0 a " + (elementos.length - 1) + "): ");
        String textoIndice = teclado.nextLine().trim();

        try {
            int indice = Integer.parseInt(textoIndice);
            System.out.println("Acceso correcto al array: índice " + indice + " -> " + elementos[indice]);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("El dato introducido no es válido.");
            if (e instanceof NumberFormatException) {
                System.out.println("Detalle: Error de formato numérico.");
            } else {
                System.out.println("Detalle: Índice fuera de los límites del array.");
            }
        }

        System.out.println();

        try {
            int n = Integer.parseInt("abc");
            System.out.println("Número parseado: " + n);
        } catch (NumberFormatException e) {
            System.out.println("Parte C (orden correcto) - Error de formato numérico: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Parte C (orden correcto) - Otra excepción: " + e.getMessage());
        }

        teclado.close();
    }
}
