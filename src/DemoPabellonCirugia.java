import java.util.ArrayList;
import java.util.Scanner;

public class DemoPabellonCirugia {
    private ArrayList<PabellonCirugia> listaPabellones;

    public DemoPabellonCirugia() {
        listaPabellones = new ArrayList<>();
    }

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }

    public void procesa() {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 6; i++) {
            System.out.println("Registro del Pabellón " + (i + 1) + ":");
            System.out.print("Ingrese número: ");
            int num = sc.nextInt();
            sc.nextLine();
            System.out.print("Ingrese especialidad: ");
            String esp = sc.nextLine();

            listaPabellones.add(new PabellonCirugia(num, esp));
        }

        for (int i = 0; i < listaPabellones.size(); i++) {
            if (i % 2 == 0) {
                listaPabellones.get(i).setEstado(Estado.OCUPADO);
            }
        }

        System.out.println("\n--- Listado de Pabellones ---");
        for (PabellonCirugia p : listaPabellones) {
            System.out.println(p.toString());
        }

        System.out.println("\n--- Verificación de Duplicados (por número) ---");
        boolean huboIguales = false;
        for (int i = 0; i < listaPabellones.size(); i++) {
            for (int j = i + 1; j < listaPabellones.size(); j++) {
                if (listaPabellones.get(i).equals(listaPabellones.get(j))) {
                    System.out.println("Pabellones iguales detectados en posiciones: " + i + " y " + j);
                    huboIguales = true;
                }
            }
        }

        if (!huboIguales) {
            System.out.println("No se encontraron pabellones iguales.");
        }
    }
}