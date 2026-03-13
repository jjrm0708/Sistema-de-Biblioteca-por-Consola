public abstract class MaterialBibliografico {
    private String titulo;
    public MaterialBibliografico(String titulo) {
        setTitulo(titulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isEmpty()) {
            System.out.println("Error: El titulo no puede estat vacio");
            this.titulo = "Sin titulo";
        } else {
            this.titulo = titulo;
        }
    }
    public abstract double calcularMulta(int diasRetraso);
    public abstract void mostrarInformacion();
 }      