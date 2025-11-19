package logica;

import dao.CiudadanoDAO;
import dao.RegistroAnualDAO;
import dao.PagoDAO;
import dao.TarifaDAO;
import modelos.Ciudadano;
import modelos.RegistroAnual;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReporteService
{

    private final CiudadanoDAO ciudadanoDAO;
    private final RegistroAnualDAO registroDAO;
    private final PagoDAO pagoDAO;
    private final TarifaDAO tarifaDAO;
    private final DeudaService deudaService;

    public ReporteService()
    {
        this.ciudadanoDAO = new CiudadanoDAO();
        this.registroDAO = new RegistroAnualDAO();
        this.pagoDAO = new PagoDAO();
        this.tarifaDAO = new TarifaDAO();
        this.deudaService = new DeudaService();
    }

    // ============================================================
    //   Lista de ciudadanos con deuda > 0
    // ============================================================
    public List<Ciudadano> obtenerCiudadanosConDeuda() throws Exception
    {
        List<Ciudadano> resultado = new ArrayList<>();

        List<Ciudadano> lista = ciudadanoDAO.listar();

        for (Ciudadano c : lista)
        {
            double deuda = deudaService.calcularDeudaHistorica(c);
            if (deuda > 0)
            {
                resultado.add(c);
            }
        }

        return resultado;
    }

    // ============================================================
    //   Deuda total del sistema (todos los ciudadanos)
    // ============================================================
    public double calcularDeudaTotalSistema() throws Exception
    {

        double total = 0;

        for (Ciudadano c : ciudadanoDAO.listar())
        {
            total += deudaService.calcularDeudaHistorica(c);
        }

        return total;
    }

    // ============================================================
    //   Reporte de cumplimiento anual (faenas)
    // ============================================================
    public List<RegistroAnual> obtenerRegistrosPorAnio(int anio) throws SQLException
    {
        return registroDAO.listarPorAnio(anio);
    }

    // ============================================================
    //   Estadísticas para dashboard
    // ============================================================
    public int contarCiudadanos() throws SQLException
    {
        return ciudadanoDAO.listar().size();
    }

    public int contarPagosDelAnio(int anio) throws SQLException
    {
        return pagoDAO.contarPagosPorAnio(anio);
    }

    public double totalPagadoEnAnio(int anio) throws SQLException
    {
        return pagoDAO.sumarPagosPorAnio(anio);
    }

    // ============================================================
    //   Reporte detallado de un ciudadano
    // ============================================================
    public double obtenerDeudaDeCiudadano(int idCiudadano) throws Exception
    {
        Ciudadano c = ciudadanoDAO.buscarPorId(idCiudadano);

        if (c == null)
        {
            throw new Exception("Ciudadano no encontrado");
        }

        return deudaService.calcularDeudaHistorica(c);
    }
}
