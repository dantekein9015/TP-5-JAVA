import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {

    private LocalDate fecha;
    private LocalTime hora;
    private Cliente cliente;  // Asociación unidireccional
    private Mesa mesa;        // Agregación

    public Reserva(LocalDate fecha, LocalTime hora, Cliente cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }
}
