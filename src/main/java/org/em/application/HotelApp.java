package org.em.application;
import org.em.io.*;
import org.em.modelo.*;
import org.em.servicio.*;


public class HotelApp {

    public static void Menu(GestionHotel servcio){
        boolean salir = true;
        int opcion;
        do {
            try{
                pintarMenu();
                opcion = Integer.parseInt(IO.readln());
                switch (opcion){
                    case 1:
                        IO.println("Consulta -- 1 -- Mostrar huéspedes y sus reservas activas");
                        IO.println();
                        String dni;
                        dni = IO.readln();
                        servcio.findHuespedByDNI(dni).ifPresent(IO::println);
                        IO.println();
                        break;
                    case 2:
                        IO.println("Consulta -- 2 -- Mostrar reservas activas (fechaSalida >= hoy)");
                        IO.println();
                        servcio.getReservasActivas().forEach(IO::println);
                        IO.println();
                        break;
                    case 3:
                        IO.println("Consulta -- 3 -- Mostrar gasto total por huésped");
                        IO.println();
                        servcio.getGastoTotalPorHuesped().forEach((huesped, precio) -> {
                            IO.println("huésped: ( " + huesped + " ) Precio Total: ( " + precio + " )");
                        });
                        IO.println();
                        break;
                    case 4:
                        IO.println("Consulta -- 4 -- Mostrar huéspedes con más reservas");
                        IO.println();
                        servcio.getHuespedesConMasReservas().forEach(IO::println);
                        IO.println();
                        break;
                    case 5:
                        IO.println("Consulta -- 5 -- Mostrar reservas de Suites");
                        IO.println();
                        servcio.getReservasSuites().forEach(IO::println);
                        IO.println();
                        break;
                    case 6:
                        IO.println("Consulta -- 6 -- Mostrar reservas agrupadas por tipo de habitación");
                        IO.println();
                        IO.println();
                        break;
                    case 7:
                        IO.println("Consulta -- 7 -- Mostrar la reserva más cara");
                        IO.println();
                        servcio.getReservaMasCara().ifPresent(IO::println);
                        IO.println();
                        break;
                    case 8:
                        IO.println();
                        IO.println("--------------------------------------");
                        IO.println("Adios, Gracias Por Usar Mi Programa :)");
                        IO.println("--------------------------------------");
                        IO.println();
                        salir = false;
                        break;
                    default:
                        IO.println();
                        IO.println("-----------------------");
                        IO.println("| Tu Opción No Valida |");
                        IO.println("-----------------------");
                        IO.println();
                        break;
                }
            }catch (Exception e){
                IO.println("Error: " + e.getMessage());
            }
        }while (salir);

    }

    public static void pintarMenu(){
        IO.println("------------------------ Menu ------------------------");
        IO.println("1. Mostrar huéspedes y sus reservas activas");
        IO.println("2. Mostrar reservas activas (fechaSalida >= hoy)");
        IO.println("3. Mostrar gasto total por huésped");
        IO.println("4. Mostrar huéspedes con más reservas");
        IO.println("5. Mostrar reservas de Suites");
        IO.println("6. Mostrar reservas agrupadas por tipo de habitación");
        IO.println("7. Mostrar la reserva más cara");
        IO.println("8. salir");
        IO.println("-----------------------------------------------------");
    }

    public static void main(String[] args) {


        GestionHotel servcio = new GestionHotel();
        Menu(servcio);
    }
}
