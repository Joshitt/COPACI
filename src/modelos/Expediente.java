package modelos;

public class Expediente {

    private int idExpediente;
    private int idCiudadano;
    private int periodoInicio;
    private int periodoFin;

    public Expediente() {}

    public int getIdExpediente() { return idExpediente; }
    public void setIdExpediente(int idExpediente) { this.idExpediente = idExpediente; }

    public int getIdCiudadano() { return idCiudadano; }
    public void setIdCiudadano(int idCiudadano) { this.idCiudadano = idCiudadano; }

    public int getPeriodoInicio() { return periodoInicio; }
    public void setPeriodoInicio(int periodoInicio) { this.periodoInicio = periodoInicio; }

    public int getPeriodoFin() { return periodoFin; }
    public void setPeriodoFin(int periodoFin) { this.periodoFin = periodoFin; }
}
