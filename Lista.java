


import java.util.Scanner;

public class Lista {
    private String[] lista;
    private int cont, tam;

    public Lista(int tam) {
        this.tam = tam;
        this.lista = new String[tam];
        this.cont = 0;
    }

    
    public void agregar(String p) throws Exception {
        if (p == null || p.trim().isEmpty()) throw new Exception("⚠ Debes ingresar un valor no vacío");
        if (cont >= tam) throw new Exception("⚠ La lista está llena");
        lista[cont++] = p;
    }

    // Eliminar el primer elemento (cola)
    public void eliminar() throws Exception {
        if (cont == 0) throw new Exception("⚠ La lista está vacía");
        for (int i = 0; i < cont - 1; i++) lista[i] = lista[i + 1];
        lista[cont - 1] = null;
        cont--;
    }

    
    public void editar(int pos, String p) throws Exception {
        if (p == null || p.trim().isEmpty()) throw new Exception("⚠ Nuevo valor vacío");
        if (pos < 0 || pos >= cont) throw new Exception("⚠ Posición inválida");
        lista[pos] = p;
    }

    
    public String mostrar() {
        if (cont == 0) return "⚠ Lista vacía";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cont; i++) sb.append(i).append(": ").append(lista[i]).append("\n");
        return sb.toString();
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tam = 0;

        // Pedir tamaño de forma segura
        while (true) {
            System.out.print("👉 Ingresa el tamaño de la lista: ");
            String line = sc.nextLine();
            try {
                tam = Integer.parseInt(line.trim());
                if (tam <= 0) {
                    System.out.println("⚠ Debe ser un número mayor que 0.");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println("⚠ Entrada inválida. Escribe un número entero.");
            }
        }

       Lista  so= new Lista(tam);

        while (true) {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Agregar");
            System.out.println("2. Eliminar");
            System.out.println("3. Editar");
            System.out.println("4. Mostrar");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            String optLine = sc.nextLine().trim();
            int opt;
            try {
                opt = Integer.parseInt(optLine);
            } catch (Exception e) {
                System.out.println("⚠ Opción inválida. Escribe un número del 1 al 5.");
                continue;
            }

            try {
                switch (opt) {
                    case 1 -> { // Agregar al final
                        System.out.print("Valor a agregar: ");
                        String val = sc.nextLine();
                        so.agregar(val);
                        System.out.println("✔ Dato agregado al final.");
                    }
                    case 2 -> { // Eliminar primer elemento
                        so.eliminar();
                        System.out.println("✔ Primer dato eliminado.");
                    }
                    case 3 -> { // Editar
                        System.out.print("Posición a editar (0.." + (so.cont - 1) + "): ");
                        String posStr = sc.nextLine();
                        int pos = Integer.parseInt(posStr.trim());
                        System.out.print("Nuevo valor: ");
                        String nuevo = sc.nextLine();
                        so.editar(pos, nuevo);
                        System.out.println("✔ Dato editado en posición " + pos);
                    }
                    case 4 -> { // Mostrar
                        System.out.println("--- Lista ---");
                        System.out.println(so.mostrar());
                    }
                    case 5 -> {
                        System.out.println("👋 Programa finalizado.");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("⚠ Opción no válida. Elige 1..5.");
                }
            } catch (NumberFormatException nfe) {
                System.out.println("⚠ Debes ingresar un número válido para la posición.");
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
