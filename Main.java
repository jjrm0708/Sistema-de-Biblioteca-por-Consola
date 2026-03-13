import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<MaterialBibliografico> biblioteca = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== BIBLIOTECA MENU PRINCIPAL ===");
            System.out.println("1. Agregar material");
            System.out.println("2. Listar materiales");
            System.out.println("3. Simular préstamo (mostrar multa)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer [cite: 48]

            switch (opcion) {
                case 1 -> agregarMaterial();
                case 2 -> listarMateriales();
                case 3 -> simularMulta();
            }
        } while (opcion != 4);
    }

    private static void agregarMaterial() {
        System.out.println("Tipo: 1.Libro, 2.Revista, 3.Pelicula");
        int tipo = sc.nextInt(); sc.nextLine();
        System.out.print("Título: ");
        String titulo = sc.nextLine();

        if (tipo == 1) {
            System.out.print("Autor: "); String autor = sc.nextLine();
            System.out.print("Páginas: "); int pag = sc.nextInt();
            biblioteca.add(new Libro(titulo, autor, pag));
        } else if (tipo == 2) {
            System.out.print("Periodicidad: "); String per = sc.nextLine();
            System.out.print("Edición: "); int ed = sc.nextInt();
            biblioteca.add(new Revista(titulo, per, ed));
        } else if (tipo == 3) {
            System.out.print("Director: "); String dir = sc.nextLine();
            System.out.print("Duración (min): "); int dur = sc.nextInt();
            biblioteca.add(new Pelicula(titulo, dir, dur));
        }
    }

    private static void listarMateriales() {
        System.out.println("\n--- Lista de Materiales ---");  // Polimorfismo en acción: m.mostrarInformacion() [cite: 30]
        for (MaterialBibliografico m : biblioteca) {
            m.mostrarInformacion();
        }
    }

    private static void simularMulta() {
        listarMateriales();
        if (biblioteca.isEmpty()) return;
        
        System.out.print("Seleccione índice del material (0, 1...): ");
        int idx = sc.nextInt();
        System.out.print("Días de retraso: ");
        int dias = sc.nextInt();
        
        double multa = biblioteca.get(idx).calcularMulta(dias);
        System.out.println("La multa a pagar es: $" + multa);
    }
}