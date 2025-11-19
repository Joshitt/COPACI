package modelos;

public class Rol {

    private int idRol;
    private String nombre; // superadmin / presidente / secretario / tesorero / vocal

    public Rol() {}

    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
