import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        Validaciones v = new Validaciones();
        boolean bandera = true;

        while (bandera) {

            System.out.println("=======  REPRODUCTOR DE MUSICA =======");
            System.out.println("1. Agregar cancion");
            System.out.println("2. Eliminar cancion");
            System.out.println("3. Ver Playlist completa");
            System.out.println("4. Siguiente >>>");
            System.out.println("5. <<< Anterior");
            System.out.println("6. Ver que suena ahora");
            System.out.println("7. Salir");
            System.out.print("Elige una opcion: ");

            int opt = v.validarEntero(sc);
            opt = v.validarRango(1, 7, opt, sc);

            switch (opt) {

                case 1:
                    System.out.print("Nombre del artista: ");
                    String artista = sc.nextLine();

                    System.out.print("Nombre de la cancion: ");
                    String titulo = sc.nextLine();

                    m.agregar(artista, titulo);
                    break;

                case 2:
                    System.out.print("Nombre de la cancion a eliminar: ");
                    String eliminarTitulo = sc.nextLine();

                    System.out.println(m.eliminar(eliminarTitulo));
                    break;

                case 3:
                    System.out.println("\nDesea ver la lista en reversa?");
                    System.out.println("1) Si");
                    System.out.println("2) No");
                    System.out.print("Elija una opcion: ");

                    int op = v.validarEntero(sc);
                    op = v.validarRango(1, 2, op, sc);

                    if (op == 1) {
                        m.mostrarReversa();
                    } else {
                        m.mostrarAdelante();
                    }
                    break;

                case 4:
                    m.reproducirSiguiente();
                    break;

                case 5:
                    m.reproducirAnterior();
                    break;

                case 6:
                    m.estado();
                    break;

                case 7:
                    System.out.println("👋 ADIOS!");
                    bandera = false;
                    break;
            }
        }

        sc.close();
    }
}