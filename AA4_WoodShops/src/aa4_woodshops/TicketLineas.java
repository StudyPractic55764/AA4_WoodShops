package aa4_woodshops;

import java.time.LocalDate;

public class TicketLineas{
    public Producto producto;
    public int cantidadProducto;
    public double subTotal;

    public TicketLineas(Producto producto, int cantidadProducto, float subTotal) {
        this.producto = producto;
        this.cantidadProducto = cantidadProducto;
        this.subTotal = subTotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidadProducto() {
        return cantidadProducto;
    }

    public void setCantidadProducto(int cantidadProducto){
        this.cantidadProducto = cantidadProducto;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }
}

