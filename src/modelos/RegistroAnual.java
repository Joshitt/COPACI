package modelos;

import java.io.Serializable;

public class RegistroAnual implements Serializable
{

    private int idRegistro;
    private int idExpediente;
    private int anio;

    // Faenas (E F M1 A M2 J1 J2 A2 S O N D)
    private boolean faena_e;
    private boolean faena_f;
    private boolean faena_m1;
    private boolean faena_a;
    private boolean faena_m2;
    private boolean faena_j1;
    private boolean faena_j2;
    private boolean faena_a2;
    private boolean faena_s;
    private boolean faena_o;
    private boolean faena_n;
    private boolean faena_d;

    // Asambleas
    private boolean asamblea_i;
    private boolean asamblea_ii;
    private boolean asamblea_iii;
    private boolean asamblea_iv;

    // Cooperaciones
    private boolean cooperacion_castillo;
    private boolean cooperacion_musica;
    private boolean cooperacion_otras;

    // Carros y gamino
    private int carros;
    private boolean gamino;

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================
    public int getIdRegistro()
    {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro)
    {
        this.idRegistro = idRegistro;
    }

    public int getIdExpediente()
    {
        return idExpediente;
    }

    public void setIdExpediente(int idExpediente)
    {
        this.idExpediente = idExpediente;
    }

    public int getAnio()
    {
        return anio;
    }

    public void setAnio(int anio)
    {
        this.anio = anio;
    }

    public boolean isFaena_e()
    {
        return faena_e;
    }

    public void setFaena_e(boolean faena_e)
    {
        this.faena_e = faena_e;
    }

    public boolean isFaena_f()
    {
        return faena_f;
    }

    public void setFaena_f(boolean faena_f)
    {
        this.faena_f = faena_f;
    }

    public boolean isFaena_m1()
    {
        return faena_m1;
    }

    public void setFaena_m1(boolean faena_m1)
    {
        this.faena_m1 = faena_m1;
    }

    public boolean isFaena_a()
    {
        return faena_a;
    }

    public void setFaena_a(boolean faena_a)
    {
        this.faena_a = faena_a;
    }

    public boolean isFaena_m2()
    {
        return faena_m2;
    }

    public void setFaena_m2(boolean faena_m2)
    {
        this.faena_m2 = faena_m2;
    }

    public boolean isFaena_j1()
    {
        return faena_j1;
    }

    public void setFaena_j1(boolean faena_j1)
    {
        this.faena_j1 = faena_j1;
    }

    public boolean isFaena_j2()
    {
        return faena_j2;
    }

    public void setFaena_j2(boolean faena_j2)
    {
        this.faena_j2 = faena_j2;
    }

    public boolean isFaena_a2()
    {
        return faena_a2;
    }

    public void setFaena_a2(boolean faena_a2)
    {
        this.faena_a2 = faena_a2;
    }

    public boolean isFaena_s()
    {
        return faena_s;
    }

    public void setFaena_s(boolean faena_s)
    {
        this.faena_s = faena_s;
    }

    public boolean isFaena_o()
    {
        return faena_o;
    }

    public void setFaena_o(boolean faena_o)
    {
        this.faena_o = faena_o;
    }

    public boolean isFaena_n()
    {
        return faena_n;
    }

    public void setFaena_n(boolean faena_n)
    {
        this.faena_n = faena_n;
    }

    public boolean isFaena_d()
    {
        return faena_d;
    }

    public void setFaena_d(boolean faena_d)
    {
        this.faena_d = faena_d;
    }

    public boolean isAsamblea_i()
    {
        return asamblea_i;
    }

    public void setAsamblea_i(boolean asamblea_i)
    {
        this.asamblea_i = asamblea_i;
    }

    public boolean isAsamblea_ii()
    {
        return asamblea_ii;
    }

    public void setAsamblea_ii(boolean asamblea_ii)
    {
        this.asamblea_ii = asamblea_ii;
    }

    public boolean isAsamblea_iii()
    {
        return asamblea_iii;
    }

    public void setAsamblea_iii(boolean asamblea_iii)
    {
        this.asamblea_iii = asamblea_iii;
    }

    public boolean isAsamblea_iv()
    {
        return asamblea_iv;
    }

    public void setAsamblea_iv(boolean asamblea_iv)
    {
        this.asamblea_iv = asamblea_iv;
    }

    public boolean isCooperacion_castillo()
    {
        return cooperacion_castillo;
    }

    public void setCooperacion_castillo(boolean cooperacion_castillo)
    {
        this.cooperacion_castillo = cooperacion_castillo;
    }

    public boolean isCooperacion_musica()
    {
        return cooperacion_musica;
    }

    public void setCooperacion_musica(boolean cooperacion_musica)
    {
        this.cooperacion_musica = cooperacion_musica;
    }

    public boolean isCooperacion_otras()
    {
        return cooperacion_otras;
    }

    public void setCooperacion_otras(boolean cooperacion_otras)
    {
        this.cooperacion_otras = cooperacion_otras;
    }

    public int getCarros()
    {
        return carros;
    }

    public void setCarros(int carros)
    {
        this.carros = carros;
    }

    public boolean isGamino()
    {
        return gamino;
    }

    public void setGamino(boolean gamino)
    {
        this.gamino = gamino;
    }

    // ============================================================
    // MÉTODOS DE LÓGICA
    // ============================================================
    /**
     * Cuenta las faenas realizadas (12 meses)
     */
    public int contarFaenas()
    {
        int count = 0;

        if (faena_e)
        {
            count++;
        }
        if (faena_f)
        {
            count++;
        }
        if (faena_m1)
        {
            count++;
        }
        if (faena_a)
        {
            count++;
        }
        if (faena_m2)
        {
            count++;
        }
        if (faena_j1)
        {
            count++;
        }
        if (faena_j2)
        {
            count++;
        }
        if (faena_a2)
        {
            count++;
        }
        if (faena_s)
        {
            count++;
        }
        if (faena_o)
        {
            count++;
        }
        if (faena_n)
        {
            count++;
        }
        if (faena_d)
        {
            count++;
        }

        return count;
    }

    /**
     * True si pagó al menos una cooperación
     */
    public boolean tieneCooperacion()
    {
        return cooperacion_castillo || cooperacion_musica || cooperacion_otras;
    }

    // ============================================================
    // toString (útil para debugging)
    // ============================================================
    @Override
    public String toString()
    {
        return "RegistroAnual { "
                + "id=" + idRegistro
                + ", anio=" + anio
                + ", faenas=" + contarFaenas()
                + ", cooperacion=" + tieneCooperacion()
                + " }";
    }
    
}
