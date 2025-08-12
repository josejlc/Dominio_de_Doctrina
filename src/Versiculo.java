class Versiculo {
    private String texto;
    private String referencia;
    private String libro;

    public Versiculo(String texto, String referencia, String libro) {
        this.texto = texto;
        this.referencia = referencia;
        this.libro = libro;
    }

    // Getters
    public String getTexto() {
        return texto;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getLibro() {
        return libro;
    }

    // Setters (opcional si necesitas modificar los atributos)
    public void setTexto(String texto) {
        this.texto = texto;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public void setLibro(String libro) {
        this.libro = libro;
    }

    // Método toString para representar el versículo de forma amigable
    @Override
    public String toString() {
        return "Versículo: \"" + texto + "\" - " + referencia + " (" + libro + ")";
    }
}

