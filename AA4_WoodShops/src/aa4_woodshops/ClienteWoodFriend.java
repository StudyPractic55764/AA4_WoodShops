package aa4_woodshops;

public class ClienteWoodFriend extends Cliente{
    private String codigoSocio;

    public ClienteWoodFriend(String nif, String nombre, String codigoSocio){
        super(nif, nombre);
        this.codigoSocio = codigoSocio;
    }

    public String getCodigoSocio() {
        return codigoSocio;
    }

    public void setCodigoSocio(String codigoSocio) {
        this.codigoSocio = codigoSocio;
    }

    public String getTipoCliente(){
        return "WoodFriend";
    }
}
