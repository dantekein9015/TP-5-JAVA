public class Pasaporte {

    private String numero;
    private String fechaEmision;
    private Foto foto;               // Composición
    private Titular titular;         // Asociación bidireccional

    public Pasaporte(String numero, String fechaEmision, Titular titular) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto("img-default", "jpg");
        this.titular = titular;
        titular.setPasaporte(this);
    }

    // Getters y setters
    public String getNumero() { return numero; }
    public String getFechaEmision() { return fechaEmision; }
    public Foto getFoto() { return foto; }
    public Titular getTitular() { return titular; }

}
