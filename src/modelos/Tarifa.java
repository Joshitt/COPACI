package modelos;

public class Tarifa {

    private int idTarifa;
    private int anio;
    private String categoria; // estudiante / normal / madre_soltera
    private double cooperacionAnual;
    private double faena;

    public Tarifa() {}

    public int getIdTarifa() { return idTarifa; }
    public void setIdTarifa(int idTarifa) { this.idTarifa = idTarifa; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getCooperacionAnual() { return cooperacionAnual; }
    public void setCooperacionAnual(double cooperacionAnual) { this.cooperacionAnual = cooperacionAnual; }

    public double getFaena() { return faena; }
    public void setFaena(double faena) { this.faena = faena; }
}
