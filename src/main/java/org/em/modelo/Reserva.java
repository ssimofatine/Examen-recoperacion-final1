package org.em.modelo;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reserva {

    //Atributos:
    private int id;
    private Huesped huesped;
    private Habitacion habitacion;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Reserva{");
        sb.append("ID: ").append(id);
        sb.append(" | ").append(huesped);
        sb.append(" | ").append(habitacion);
        sb.append(" | Entrada: ").append(fechaEntrada);
        sb.append(" | Salida: ").append(fechaSalida);
        sb.append('}');
        return sb.toString();
    }


    //double calcularPrecioTotal() → devuelve precioPorNoche × número de noches (usa
    //ChronoUnit.DAYS.between(fechaEntrada, fechaSalida)

    public double calcularPrecioTotal(){
        double v = habitacion.getPrecioPorNoche() * ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        return v;
    }

    //boolean estaActiva() → devuelve true si fechaSalida es posterior o igual a la fecha actual
    public boolean estaActiva(){
        LocalDate hoy = LocalDate.now();
        if (this.fechaSalida.isBefore(hoy)){
            IO.println("si fechaSalida es posterior o igual a la fecha actual");
            return true;
        }
        return false;
    }

}
