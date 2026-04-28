package aa4_woodshops;

public abstract class Cliente {
    protected String nif;
    protected String nombre;

    public Cliente(String nif, String nombre) {
        this.nif = nif;
        this.nombre = nombre;
    }

    public String getNif(){
        return nif;
    }

    public void setNif(String nif){
        this.nif = nif;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public abstract String getTipoCliente();
}



