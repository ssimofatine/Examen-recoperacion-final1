package org.em.modelo;
import lombok.*;


@Data
@AllArgsConstructor
@NoArgsConstructor

//Habitacion (clase abstracta)
public abstract class Habitacion {
    //Atributos:
    protected int numero;
    protected String descripcion;
    protected double precioPorNoche;
    protected boolean disponible;


    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Habitacion{");
        sb.append("Numero:").append(numero);
        sb.append(" | ").append(descripcion);
        sb.append(" | ").append(precioPorNoche).append("$");
        sb.append(" | ").append(disponible ? "Si" : "No");
        sb.append('}');
        return sb.toString();
    }
}
