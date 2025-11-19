package modelos;

public class Usuario
{

    private int idUsuario;
    private Integer idCiudadano; // puede ser null
    private String username;
    private String passwordHash;
    private int idRol;
    private boolean activo;
    private String rolNombre;

    public Usuario()
    {
    }

    public int getIdUsuario()
    {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario)
    {
        this.idUsuario = idUsuario;
    }

    public Integer getIdCiudadano()
    {
        return idCiudadano;
    }

    public void setIdCiudadano(Integer idCiudadano)
    {
        this.idCiudadano = idCiudadano;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getPasswordHash()
    {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash)
    {
        this.passwordHash = passwordHash;
    }

    public int getIdRol()
    {
        return idRol;
    }

    public void setIdRol(int idRol)
    {
        this.idRol = idRol;
    }

    public boolean isActivo()
    {
        return activo;
    }

    public void setActivo(boolean activo)
    {
        this.activo = activo;
    }

    public String getRolNombre()
    {
        return rolNombre;
    }

    public void setRolNombre(String rolNombre)
    {
        this.rolNombre = rolNombre;
    }

}
