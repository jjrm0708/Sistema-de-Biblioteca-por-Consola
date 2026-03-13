public class Pelicula extends MaterialBibliografico {
    private int duracion;
    private String director;

    public Pelicula(String titulo, String director, int duracion) {
        super(titulo);
        this.director = director;
        this.duracion = duracion;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 3) ? diasRetraso * 10000 : 0;
    }

    @Override
    public void mostrarInformacion() {
        System.out.printf("[PELÍCULA] Título: %s | Director: %s | Duración: %d min%n", getTitulo(), director, duracion);
    }
}