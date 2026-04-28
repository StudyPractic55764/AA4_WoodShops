package aa4_woodshops;

public class Barniz extends Producto{

    public int mililitros;
    public Color color;

    public Barniz(String codigo, String descripcion, Proveedor nombreProveedor, double precioVenta, int stock, int mililitros, Color color) {
        super(codigo, descripcion, nombreProveedor, precioVenta, stock);
        this.mililitros = mililitros;
        this.color = color;
    }

    public int getMililitros() {
        return mililitros;
    }

    public void setMililitros(int mililitros) {
        this.mililitros = mililitros;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
