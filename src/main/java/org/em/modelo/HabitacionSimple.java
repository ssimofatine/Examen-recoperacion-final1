package org.em.modelo;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
public class HabitacionSimple extends Habitacion{
    private boolean tieneBanyo;

    public HabitacionSimple(int numero, String descripcion, double precioPorNoche, boolean disponible, boolean tieneBanyo) {
        super(numero, descripcion, precioPorNoche, disponible);
        this.tieneBanyo = tieneBanyo;
    }
}
