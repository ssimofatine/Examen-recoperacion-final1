package org.em.modelo;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Huesped {
    //Atributos:
    private String dni;
    private String nombre;
    private String email;
    private String telefono;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Huesped{");
        sb.append("DNI: ").append(dni);
        sb.append(" | ").append(nombre);
        sb.append(" | ").append(email);
        sb.append(" | ").append(telefono);
        sb.append('}');
        return sb.toString();
    }
}
