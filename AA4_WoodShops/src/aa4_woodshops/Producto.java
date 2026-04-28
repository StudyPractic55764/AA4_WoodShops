package aa4_woodshops;

public abstract class Producto {
    protected String codigo;
    protected String descripcion;
    protected  Proveedor nombreProveedor;
    protected double precioVenta;
    protected int stock;

    public Producto(String codigo, String descripcion, Proveedor nombreProveedor, double precioVenta, int stock) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.nombreProveedor = nombreProveedor;
        this.precioVenta = precioVenta;
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Proveedor getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(Proveedor nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
