
package sistemasoperativos;

import java.util.Scanner;

public class SistemasOperativos {

    /**
     * @param args the command line arguments
     */
    static int tam, cont, opt;
    static String[] lista;

    public SistemasOperativos(int tam) {
        this.tam = tam;
        lista = new String[tam];
        cont = 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingresa el tamaño");
        int t = sc.nextInt();

        String p = "";
        SistemasOperativos so = new SistemasOperativos(t);

        do {
            System.out.println("1- add\n"
                    + "2- del\n"
                    + "3- edit\n"
                    + "4 show\n"
                    + "5- exit");
            switch (opt = sc.nextInt()) {
                  case 1:
                    System.out.print("Valor a agregar: ");
                    agregar(p = sc.next());
                    break;
                case 2:
                    eliminar();
                    break;
                case 3:
                    System.out.print("Posición a editar: ");
                    int pos = sc.nextInt();
                    System.out.print("Nuevo valor: ");
                    String nuevo = sc.next();
                    editar(pos, nuevo);
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Error: opción inválida.");
            }
        } while (opt != 5);
    }

    public static void agregar(String p) {
        if (cont >= tam) {
            System.out.println("No se puede agregar más elementos.");
            return;
        }
        lista[cont] = p;        
        System.out.println("Dato agregado: " + p + " en pos: " + cont);
        cont++;
    }

    public static void eliminar() {
        if (cont == 0) {
            System.out.println("No hay elementos para eliminar.");
            return;
        }
        System.out.println("Dato eliminado: " + lista[0]);
        for (int i = 0; i < cont - 1; i++) {
            lista[i] = lista[i + 1];
        }
        cont--;
    }

    public static void editar(int pos, String p) {
        if (pos < 0 || pos >= cont) {
            System.out.println("Solo puedes editar entre 0 y " + (cont - 1));
            return;
        }
        System.out.println("Valor en pos " + pos + " cambiado de " + lista[pos] + " a " + p);
        lista[pos] = p;
    }

    public static void mostrar() {
        if (cont == 0) {
            System.out.println("?La lista está vacía.");
            return;
        }
        System.out.println("Lista actual:");
        for (int i = 0; i < cont; i++) {
            System.out.println("[" + i + "] " + lista[i]);
        }
    }
}