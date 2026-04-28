package aa4_woodshops;

public class Articulo extends Producto{

    public Articulos articulo;

    public Articulo(String codigo, String descripcion, Proveedor nombreProveedor, double precioVenta, int stock, Articulos articulo) {
        super(codigo, descripcion, nombreProveedor, precioVenta, stock);
        this.articulo = articulo;
    }

    public Articulos getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulos articulo) {
        this.articulo = articulo;
    }
}
