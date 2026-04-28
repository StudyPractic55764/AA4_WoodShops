package aa4_woodshops;

public class Tablero extends Producto {
    private double altura;
    private double ancho;
    private TipoTablero tipoTablero;

    public Tablero(String codigo, String descripcion, Proveedor nombreProveedor, double precioVenta, int stock, double altura, double ancho, TipoTablero tipoTablero) {
        super(codigo, descripcion, nombreProveedor, precioVenta, stock);
        this.altura = altura;
        this.ancho = ancho;
        this.tipoTablero = tipoTablero;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public TipoTablero getTipoTablero() {
        return tipoTablero;
    }

    public void setTipoTablero(TipoTablero tipoTablero) {
        this.tipoTablero = tipoTablero;
    }
}

