public class Metodos {

    private Nodo primero = null;
    private Nodo ultimo = null;
    private Nodo reproduciendo = null;

    public void agregar(String artista, String titulo) {

        Cancion nuevaCancion = new Cancion(artista, titulo);
        Nodo nodoNuevo = new Nodo(nuevaCancion);

        if (primero == null) {
            primero = nodoNuevo;
            ultimo = nodoNuevo;

            primero.siguiente = primero;
            primero.anterior = primero;

            reproduciendo = primero;
        } else {
            ultimo.siguiente = nodoNuevo;
            nodoNuevo.anterior = ultimo;

            nodoNuevo.siguiente = primero;
            primero.anterior = nodoNuevo;

            ultimo = nodoNuevo;
        }

        System.out.println("'" + titulo + "' ha sido agregada a la playlist.");
    }

    public String eliminar(String titulo) {

        if (primero == null) {
            return " No hay canciones en la lista.";
        }

        Nodo actual = primero;

        do {
            if (actual.dato.Titulo.equalsIgnoreCase(titulo)) {

                // Si solo hay una canción
                if (actual == primero && actual == ultimo) {
                    primero = null;
                    ultimo = null;
                    reproduciendo = null;
                    return "✅ La cancion '" + titulo + "' fue eliminada.";
                }

                // Si la canción eliminada es la que se reproduce
                if (actual == reproduciendo) {
                    reproduciendo = actual.siguiente;
                }

                // Ajustar enlaces
                actual.anterior.siguiente = actual.siguiente;
                actual.siguiente.anterior = actual.anterior;

                // Si es primero o ultimo
                if (actual == primero) {
                    primero = actual.siguiente;
                }
                if (actual == ultimo) {
                    ultimo = actual.anterior;
                }

                return " La cancion '" + titulo + "' fue eliminada.";
            }

            actual = actual.siguiente;

        } while (actual != primero);

        return " La cancion '" + titulo + "' no esta en la lista.";
    }

    public void mostrarAdelante() {

        if (primero == null) {
            System.out.println(" No hay canciones en la lista.");
            return;
        }

        Nodo actual = primero;
        System.out.println("\n PLAYLIST COMPLETA (ADELANTE):");

        do {
            System.out.println("Artista: " + actual.dato.Artista + " | Cancion: " + actual.dato.Titulo);
            actual = actual.siguiente;
        } while (actual != primero);

        System.out.println();
    }

    public void mostrarReversa() {

        if (ultimo == null) {
            System.out.println(" No hay canciones en la lista.");
            return;
        }

        Nodo actual = ultimo;
        System.out.println("\n PLAYLIST COMPLETA (REVERSA):");

        do {
            System.out.println("Artista: " + actual.dato.Artista + " | Cancion: " + actual.dato.Titulo);
            actual = actual.anterior;
        } while (actual != ultimo);

        System.out.println();
    }

    public void reproducirSiguiente() {

        if (reproduciendo == null) {
            System.out.println(" No hay canciones en la lista.");
            return;
        }

        reproduciendo = reproduciendo.siguiente;
        estado();
    }

    public void reproducirAnterior() {

        if (reproduciendo == null) {
            System.out.println(" No hay canciones en la lista.");
            return;
        }

        reproduciendo = reproduciendo.anterior;
        estado();
    }

    public void estado() {

        if (reproduciendo == null) {
            System.out.println(" No hay canciones en la lista.");
            return;
        }

        System.out.println("\n----------------------------------------");
        System.out.println("<< CANCION ANTERIOR: " + reproduciendo.anterior.dato.Titulo);
        System.out.println(" ARTISTA: " + reproduciendo.anterior.dato.Artista);
        System.out.println("----------------------------------------");
        System.out.println("  CANCION ACTUAL: " + reproduciendo.dato.Titulo);
        System.out.println(" ARTISTA: " + reproduciendo.dato.Artista);
        System.out.println("----------------------------------------");
        System.out.println(">>  CANCION SIGUIENTE: " + reproduciendo.siguiente.dato.Titulo);
        System.out.println(" ARTISTA: " + reproduciendo.siguiente.dato.Artista);
        System.out.println("----------------------------------------\n");
    }
}
