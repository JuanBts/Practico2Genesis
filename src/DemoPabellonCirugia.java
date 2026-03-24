import java.util.Scanner;

public class DemoPabellonCirugia {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PabellonCirugia[] pabellones = new PabellonCirugia[6];

        for (int i = 0; i < pabellones.length; i++) {

            System.out.println("Pabellon " + (i + 1));

            int numero;
            do {
                System.out.print("Ingrese numero: ");
                numero = sc.nextInt();
            } while (numero <= 0);

            sc.nextLine();

            String especialidad;
            do {
                System.out.print("Ingrese especialidad: ");
                especialidad = sc.nextLine();
            } while (especialidad.isEmpty());

            pabellones[i] = new PabellonCirugia(numero, especialidad);
        }

        // posiciones pares ocupadas
        for (int i = 0; i < pabellones.length; i += 2) {
            pabellones[i].setDisponible(false);
        }

        System.out.println("Listado de pabellones");

        for (int i = 0; i < pabellones.length; i++) {
            System.out.println("Posicion " + i + ": " + pabellones[i]);
        }

        boolean hayIguales = false;

        System.out.println("Pabellones con mismo numero:");

        for (int i = 0; i < pabellones.length; i++) {
            for (int j = i + 1; j < pabellones.length; j++) {

                if (pabellones[i].equals(pabellones[j])) {
                    System.out.println("Posiciones " + i + " y " + j + " son iguales");
                    hayIguales = true;
                }

            }
        }

        if (!hayIguales) {
            System.out.println("No hay pabellones iguales");
        }

        sc.close();
    }
}