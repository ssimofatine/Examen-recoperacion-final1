package org.em.io;
import org.em.io.*;
import org.em.modelo.*;
import org.em.servicio.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CargarDatos {
    public static GestionHotel cargarDesdeCSV() throws IOException {
        GestionHotel hotel = new GestionHotel();

        List<Huesped> listHuespeds = Files.lines(Path.of("/src/main/resources/huespedes.csv"))
                .skip(1)
                .map(h -> {
                    List<String> c = List.of(h.split(","));
                    return new Huesped(
                            c.get(0),
                            c.get(1),
                            c.get(2),
                            c.get(3)
                    );
                })
                .toList();

        listHuespeds.forEach(hotel::addHuesped);

        List<Habitacion> listHabitacion = Files.lines(Path.of("/src/main/resources/habitaciones.csv"))
                .skip(1)
                .map(linea -> {
                    List<String> c = List.of(linea.split(","));
                    int id = Integer.parseInt(c.get(0));
                    String descripcion = c.get(1);
                    double precioPorNoche = Double.parseDouble(c.get(2));
                    boolean disponible = Boolean.parseBoolean(c.get(3));
                    String tipo = c.get(4);
                    String atributoExtra = c.get(5);

                    Habitacion habitacion = null;

                    if (tipo.equalsIgnoreCase("Simple")){
                        habitacion = new HabitacionSimple(id,descripcion,precioPorNoche,disponible,Boolean.parseBoolean(atributoExtra));
                    } else if (tipo.equalsIgnoreCase("Doble")) {
                        habitacion = new HabitacionDoble(id,descripcion,precioPorNoche,disponible,Boolean.parseBoolean(atributoExtra));
                    } else if (tipo.equalsIgnoreCase("Suite")) {
                        habitacion = new Suite(id,descripcion,precioPorNoche,disponible,12);
                    }

                    listHuespeds.stream()
                            .filter(h -> h.getDni().equals(tipo))
                            .findFirst()
                            .ifPresent(IO::println);

                    return habitacion;
                })
                .toList();

        List<Reserva> listReserva = Files.lines(Path.of("/src/main/resources/reservas.csv"))
                .skip(1)
                .map(r -> {
                    List<String> c = List.of(r.split(","));
                    int id = Integer.parseInt(c.get(0));
                    Huesped huesped = c.get(1);
                    Habitacion lista1Habitacion = listHabitacion.stream()
                            .filter()

                })
                .toList();


        return null;
    }
}
