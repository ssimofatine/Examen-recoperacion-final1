package org.em.modelo;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
public class Suite extends Habitacion{
    private int numHabitaciones;

    public Suite(int numero, String descripcion, double precioPorNoche, boolean disponible, int numHabitaciones) {
        super(numero, descripcion, precioPorNoche, disponible);
        this.numHabitaciones = numHabitaciones;
    }
}
