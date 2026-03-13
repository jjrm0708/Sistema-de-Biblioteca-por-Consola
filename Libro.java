public class Libro extends MaterialBibliografico {
    private String autor;
    private int numPaginas;

    public Libro(String titulo, String autor, int numPaginas) {
        super(titulo);
        this.numPaginas = numPaginas;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        if (diasRetraso <= 0) return 0;
        return diasRetraso * 5000;
    }

    @Override
    public void mostrarInformacion() {
        System.out.printf("[LIBRO] Título: %s | Autor: %s | Páginas: %d%n", getTitulo(), autor, numPaginas);
    }   
}
