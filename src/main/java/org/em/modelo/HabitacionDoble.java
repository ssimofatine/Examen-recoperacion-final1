package org.em.modelo;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
public class HabitacionDoble extends Habitacion{
    private boolean tieneVistasAlMar;

    public HabitacionDoble(int numero, String descripcion, double precioPorNoche, boolean disponible, boolean tieneVistasAlMar) {
        super(numero, descripcion, precioPorNoche, disponible);
        this.tieneVistasAlMar = tieneVistasAlMar;
    }
}
