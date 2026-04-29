package aa4_woodshops;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tienda {

    private String nombre;
    private List<Producto> productos;
    private List<Ticket> tickets;

    public Tienda(String nombre, List<Producto> productos) {
        this.nombre = nombre;
        this.productos = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }

    public void anadirProducto(Producto p){
        if (p != null) {
            productos.add(p);
            System.out.println("Se ha añadido el producto con el código " + p.getCodigo() + ".");
        } else {
            System.out.println("Este producto no es válido");
        }
    }

    public List<Producto> listarTipo(Class<?> tipo){
        List<Producto> resultado = new ArrayList<>();

        for (Producto p : productos) {
            if (tipo.isInstance(p)) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    public void anadirTicket(Ticket t) {
        tickets.add(t);
        System.out.println("Se ha añadido un nuevo tickets a la tienda.");
    }
/***
 public List<Ticket> listarTickets(LocalDate fechaInicio, LocalDate fechaFin) {
 List<Ticket> resultado = new ArrayList<>();

 if (fechaInicio == null | fechaFin == null){
 System.out.println("Error: Introduzca ambas fechas");
 return resultado;
 }
 for(Ticket t : tickets) {
 LocalDate fecha = tickets().getFecha();
 resultado.add(t);
 }
 return resultado;
 }

 ***/
}
