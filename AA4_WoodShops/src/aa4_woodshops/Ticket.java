package aa4_woodshops;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ticket {
    public int numeroTicket;
    public LocalDate fecha;
    public Cliente cliente;
    public List<TicketLineas> lineas;

    public Ticket(int numeroTicket, LocalDate fecha, Cliente cliente, List<TicketLineas> lineas) {

        this.numeroTicket = numeroTicket;
        this.fecha = fecha;
        this.cliente = cliente;
        this.lineas = lineas;


    }

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public void setNumeroTicket(int numeroTicket){
        this.numeroTicket = numeroTicket;
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<TicketLineas> getLineas() {
        return lineas;
    }

    public void setLineas(List<TicketLineas> lineas) {
        this.lineas = lineas;
    }


}


