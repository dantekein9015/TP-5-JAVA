public class Documento {

    private String titulo;
    private String contenido;
    private FirmaDigital firma;   // Composición

    public Documento(String titulo, String contenido, Usuario usuario) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firma = new FirmaDigital("hash123", "2025-01-01", usuario);
    }
}

