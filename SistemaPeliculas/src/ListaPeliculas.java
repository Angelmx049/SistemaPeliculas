public class ListaPeliculas {
    private Nodo cabeza;

    public void agregar(Pelicula p) {
        Nodo nuevo = new Nodo(p);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
        System.out.println("✅ Película agregada: " + p.getTitulo());
    }

    public void eliminar(String codigo) {
        if (cabeza == null) return;

        if (cabeza.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
            cabeza = cabeza.siguiente;
            System.out.println("🗑️ Película eliminada.");
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
            System.out.println("🗑️ Película eliminada.");
        } else {
            System.out.println("❌ No se encontró la película.");
        }
    }

    public Pelicula buscar(String codigo) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.pelicula.getCodigo().equalsIgnoreCase(codigo)) {
                return aux.pelicula;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    public void mostrarDisponibles() {
        Nodo aux = cabeza;
        System.out.println("🎞️ Películas disponibles:");
        while (aux != null) {
            if (aux.pelicula.getCantidadDisponible() > 0)
                System.out.println(aux.pelicula);
            aux = aux.siguiente;
        }
    }

    public void mostrarPorGenero(String genero) {
        Nodo aux = cabeza;
        System.out.println("🎭 Películas del género " + genero + ":");
        while (aux != null) {
            if (aux.pelicula.getGenero().equalsIgnoreCase(genero))
                System.out.println(aux.pelicula);
            aux = aux.siguiente;
        }
    }

    public void mostrarMasRentadas() {
        if (cabeza == null) {
            System.out.println("No hay películas.");
            return;
        }
        Nodo aux = cabeza;
        Pelicula max = cabeza.pelicula;
        while (aux != null) {
            if (aux.pelicula.getVecesRentada() > max.getVecesRentada())
                max = aux.pelicula;
            aux = aux.siguiente;
        }
        System.out.println("🔥 Película más rentada: " + max.getTitulo() + " (" + max.getVecesRentada() + " veces)");
    }

    public void mostrarMenosRentadas() {
        if (cabeza == null) {
            System.out.println("No hay películas.");
            return;
        }
        Nodo aux = cabeza;
        Pelicula min = cabeza.pelicula;
        while (aux != null) {
            if (aux.pelicula.getVecesRentada() < min.getVecesRentada())
                min = aux.pelicula;
            aux = aux.siguiente;
        }
        System.out.println("💤 Película menos rentada: " + min.getTitulo() + " (" + min.getVecesRentada() + " veces)");
    }
}
