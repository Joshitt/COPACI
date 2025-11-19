package modelos;

import java.sql.Date;

public class Pago {

    private int idPago;
    private int idCiudadano;
    private String tipo; // faena / cooperacion / donacion
    private String concepto;
    private double monto;
    private Date fechaPago;
    private int anioAplica;

    public Pago() {}

    // Getters y setters
    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public int getIdCiudadano() { return idCiudadano; }
    public void setIdCiudadano(int idCiudadano) { this.idCiudadano = idCiudadano; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getConcepto() { return concepto; }
    public void setConcepto(String concepto) { this.concepto = concepto; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public Date getFechaPago() { return fechaPago; }
    public void setFechaPago(Date fechaPago) { this.fechaPago = fechaPago; }

    public int getAnioAplica() { return anioAplica; }
    public void setAnioAplica(int anioAplica) { this.anioAplica = anioAplica; }
}
