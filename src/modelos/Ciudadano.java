package modelos;

import java.sql.Date;

public class Ciudadano {

    private int idCiudadano;
    private String nombre;
    private String apellidos;
    private Date fechaNacimiento;

    private String lugarNacimiento;
    private String domicilio;
    private String telefono;

    private String estadoCivil;
    private String ocupacion;
    private String gradoEstudios;

    private boolean originarioAlmaya;
    private String certificadoNumero;

    private String tipo;      // Normal / Exteriormente
    private String categoria; // estudiante / normal / madre_soltera

    private Date fechaAlta;
    private boolean fallecido;
    private Date fechaFallecimiento;

    public Ciudadano() {}

    // ----- GETTERS Y SETTERS -----

    public int getIdCiudadano() { return idCiudadano; }
    public void setIdCiudadano(int idCiudadano) { this.idCiudadano = idCiudadano; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getLugarNacimiento() { return lugarNacimiento; }
    public void setLugarNacimiento(String lugarNacimiento) { this.lugarNacimiento = lugarNacimiento; }

    public String getDomicilio() { return domicilio; }
    public void setDomicilio(String domicilio) { this.domicilio = domicilio; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }

    public String getOcupacion() { return ocupacion; }
    public void setOcupacion(String ocupacion) { this.ocupacion = ocupacion; }

    public String getGradoEstudios() { return gradoEstudios; }
    public void setGradoEstudios(String gradoEstudios) { this.gradoEstudios = gradoEstudios; }

    public boolean isOriginarioAlmaya() { return originarioAlmaya; }
    public void setOriginarioAlmaya(boolean originarioAlmaya) { this.originarioAlmaya = originarioAlmaya; }

    public String getCertificadoNumero() { return certificadoNumero; }
    public void setCertificadoNumero(String certificadoNumero) { this.certificadoNumero = certificadoNumero; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Date getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(Date fechaAlta) { this.fechaAlta = fechaAlta; }

    public boolean isFallecido() { return fallecido; }
    public void setFallecido(boolean fallecido) { this.fallecido = fallecido; }

    public Date getFechaFallecimiento() { return fechaFallecimiento; }
    public void setFechaFallecimiento(Date fechaFallecimiento) { this.fechaFallecimiento = fechaFallecimiento; }
}
