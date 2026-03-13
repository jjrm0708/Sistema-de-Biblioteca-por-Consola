public class Revista extends MaterialBibliografico {
    private String periodicidad;
    private int edicion;
    public Revista(String titulo, String periodicidad, int edicion) {
        super(titulo);
        this.periodicidad = periodicidad;
        this.edicion = edicion;
    }

    @Override

    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? 0 : diasRetraso * 3000;
    }

    @Override

    public void mostrarInformacion() {
        System.out.printf("[Revista] Título: %s | Periodicidad: %s | Edición: %d%n", getTitulo(), periodicidad, edicion);
    }
}

