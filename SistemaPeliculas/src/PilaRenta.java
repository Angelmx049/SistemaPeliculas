import java.util.Stack;

public class PilaRenta {
    private Stack<Pelicula> pila = new Stack<>();

    public void rentarPelicula(Pelicula p) {
        if (p.getCantidadDisponible() > 0) {
            p.rentar();
            pila.push(p);
            System.out.println("🎬 Rentaste: " + p.getTitulo());
        } else {
            System.out.println("No hay copias disponibles para renta.");
        }
    }

    public void devolverPelicula() {
        if (!pila.isEmpty()) {
            Pelicula p = pila.pop();
            p.devolver();
            System.out.println("Devolviste: " + p.getTitulo());
        } else {
            System.out.println("No hay películas para devolver.");
        }
    }

    public void mostrarRentas() {
        if (pila.isEmpty()) {
            System.out.println("No hay películas rentadas actualmente.");
            return;
        }
        System.out.println(" Películas rentadas actualmente:");
        for (Pelicula p : pila) {
            System.out.println(p);
        }
    }
}
