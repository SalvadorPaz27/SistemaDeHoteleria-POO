package modelo;

import java.util.Date;

public interface IGestionRecepcion {
    void registrarHuesped(Huesped nuevoHuesped);
    void crearReserva(Huesped huesped, Habitacion habitacion, Date[] rangoFechas);
    void registrarCheckIn(Reserva reserva);
    void registrarCheckOut(Estadia estadia);
    ComprobantePago procesarPago(Estadia estadia, MetodoPago metodo);
}