public class Pelicula {
    private String codigo;
    private String titulo;
    private String genero;
    private int duracion;
    private int cantidadDisponible;
    private int vecesRentada;

    public Pelicula(String codigo, String titulo, String genero, int duracion, int cantidadDisponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.cantidadDisponible = cantidadDisponible;
        this.vecesRentada = 0;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getGenero() { return genero; }
    public int getDuracion() { return duracion; }
    public int getCantidadDisponible() { return cantidadDisponible; }
    public int getVecesRentada() { return vecesRentada; }

    public void rentar() {
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
            vecesRentada++;
        } else {
            System.out.println("❌ No hay copias disponibles de " + titulo);
        }
    }

    public void devolver() {
        cantidadDisponible++;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + titulo + " | " + genero + " | " + duracion + " min | Disp: "
                + cantidadDisponible + " | Rentas: " + vecesRentada;
    }
}
