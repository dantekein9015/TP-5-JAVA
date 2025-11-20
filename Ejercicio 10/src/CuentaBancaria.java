public class CuentaBancaria {

    private String cbu;
    private double saldo;
    private ClaveSeguridad clave;  // Composición
    private Titular titular;       // Asociación bidireccional

    public CuentaBancaria(String cbu, double saldo, Titular titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = new ClaveSeguridad("ABC123", "2024-12-01");
        this.titular = titular;
        titular.setCuenta(this);
    }
}
