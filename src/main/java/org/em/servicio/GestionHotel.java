package org.em.servicio;
import org.em.modelo.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;

public class GestionHotel {
    //Atributos:
    private final List<Huesped> huespedes;
    private final List<Reserva> reservas;


    //Métodos: constructor, getters, setters, toString()

    public GestionHotel() {
        this.huespedes = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public List<Huesped> getHuespedes() {
        return huespedes;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("GestionHotel{");
        sb.append("huespedes=").append(huespedes);
        sb.append(", reservas=").append(reservas);
        sb.append('}');
        return sb.toString();
    }

    //Métodos básicos:

    public void addHuesped(Huesped h){
        this.huespedes.add(h);
    }

    public void addReserva(Reserva r){
        this.reservas.add(r);
    }

    public void removeHuesped(String dni){
        this.huespedes.removeIf(r -> r.getDni().equals(dni));
    }

    public void removeReserva(int id){
        this.reservas.removeIf(r -> r.getId() == id);
    }

    // Devuelve el huésped con ese DNI
    public Optional<Huesped> findHuespedByDNI(String dni){
        return huespedes.stream()
                .filter(h -> h.getDni().equals(dni))
                .findFirst();
    }

    // Devuelve las reservas cuya fechaSalida >= hoy
    public List<Reserva> getReservasActivas(){
        LocalDate hoy = LocalDate.now();
        return reservas.stream()
                .filter(r -> r.getFechaSalida().isAfter(hoy) && r.getFechaSalida().equals(hoy))
                .toList();
    }

    // Devuelve las reservas cuya fechaEntrada esté entre desde y hasta (inclusive)
    public List<Reserva> getReservasEnRango(LocalDate desde, LocalDate hasta){
        return reservas.stream()
                .filter(r -> r.getFechaEntrada().equals(desde))
                .filter(r -> r.getFechaSalida().equals(hasta))
                .toList();
    }

    // Devuelve el total gastado por cada huésped (suma de calcularPrecioTotal() de sus reservas)
    public Map<Huesped, Double> getGastoTotalPorHuesped(){
        return reservas.stream()
                .collect(Collectors.groupingBy(Reserva::getHuesped, Collectors.summingDouble(Reserva::calcularPrecioTotal)));
    }

    // Devuelve los huéspedes ordenados de mayor a menor número de reservas
    public List<Huesped> getHuespedesConMasReservas(){
        return reservas.stream()
                .collect(Collectors.groupingBy(Reserva::getHuesped, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .toList();
    }

    // Devuelve todas las reservas cuya habitación sea una Suite
    public List<Reserva> getReservasSuites(){
        return reservas.stream()
                .filter(r -> r.getHabitacion() instanceof Suite)
                .toList();
    }

    //Métodos adicionales (Streams avanzados):

    // Agrupa las reservas según el tipo de habitación
    // (nombre simple de la clase: "Suite", "HabitacionDoble", "HabitacionSimple")
    //public Map<String, List<Reserva>> getReservasPorTipoHabitacion(){
    //        return reservas.stream()
    //                .collect(Collectors.groupingBy(r -> r.getHabitacion(), Collectors.toList()));
    //    }

    // Devuelve cuántas reservas ha realizado cada huésped
    public Map<Huesped, Long> getNumeroReservasPorHuesped(){
        return reservas.stream()
                .collect(Collectors.groupingBy(Reserva::getHuesped, Collectors.counting()));
    }

    // Agrupa las reservas por fecha de entrada, ordenadas cronológicamente
    public Map<LocalDate, List<Reserva>> getReservasAgrupadasPorFechaEntrada(){
           return reservas.stream()
                   .collect(Collectors.groupingBy(Reserva::getFechaEntrada, Collectors.toList()));
        }

    // Devuelve el gasto medio por reserva de cada huésped
    public Map<Huesped, Double> getGastoMedioPorHuesped(){
        return reservas.stream()
                .collect(Collectors.groupingBy(Reserva::getHuesped, Collectors.averagingDouble(Reserva::calcularPrecioTotal)));
    }

    // Devuelve la reserva con mayor precio total calculado
    public Optional<Reserva> getReservaMasCara(){
            return reservas.stream()
                    .max(Comparator.comparing(Reserva::calcularPrecioTotal));
        }
}
