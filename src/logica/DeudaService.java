package logica;

import dao.PagoDAO;
import dao.RegistroAnualDAO;
import dao.TarifaDAO;
import modelos.Ciudadano;
import modelos.RegistroAnual;
import modelos.Tarifa;

import java.util.List;

public class DeudaService {

    private final TarifaDAO tarifaDAO;
    private final RegistroAnualDAO registroDAO;
    private final PagoDAO pagoDAO;

    public DeudaService() {
        tarifaDAO = new TarifaDAO();
        registroDAO = new RegistroAnualDAO();
        pagoDAO = new PagoDAO();
    }

    // ============================================================
    //   Cálculo de deuda histórica (HU-5)
    // ============================================================
    public double calcularDeudaHistorica(Ciudadano c) throws Exception {

        int anioNacimiento = c.getFechaNacimiento().toLocalDate().getYear();
        int anioInicio = anioNacimiento + 18; // a partir de los 18 años
        int anioActual = java.time.Year.now().getValue();

        double deudaTotal = 0;

        for (int anio = anioInicio; anio <= anioActual; anio++) {
            deudaTotal += calcularDeudaAnual(c, anio);
        }

        return deudaTotal;
    }

    // ============================================================
    //   Cálculo de deuda por año
    // ============================================================
    public double calcularDeudaAnual(Ciudadano c, int anio) throws Exception {

        RegistroAnual registro = registroDAO.buscarPorCiudadanoYAnio(c.getIdCiudadano(), anio);
        Tarifa tarifa = tarifaDAO.buscarPorAnioCategoria(anio, c.getCategoria());

        if (tarifa == null) {
            // Si no hay tarifa del año → usar tarifa del último disponible
            Integer ultimo = tarifaDAO.obtenerUltimoAnio(c.getCategoria());
            if (ultimo != null) {
                tarifa = tarifaDAO.buscarPorAnioCategoria(ultimo, c.getCategoria());
            }
        }

        if (tarifa == null) {
            throw new Exception("No hay tarifas disponibles para categoría: " + c.getCategoria());
        }

        // ----- 1. Cálculo de faenas -----
        int faenasRealizadas = (registro != null)
                ? registro.contarFaenas()
                : 0;

        int faenasRequeridas = 12;
        int faenasFaltantes = Math.max(0, faenasRequeridas - faenasRealizadas);

        double deudaFaenas = faenasFaltantes * tarifa.getFaena();

        // ----- 2. Cooperación anual -----
        boolean coopPagada = (registro != null) && registro.tieneCooperacion();

        double deudaCooperacion = coopPagada ? 0 : tarifa.getCooperacionAnual();

        // ----- 3. Restar pagos -----
        double pagos = pagoDAO.sumarPagosPorCiudadanoYAnio(c.getIdCiudadano(), anio);

        // ----- Total anual -----
        double totalAnual = deudaFaenas + deudaCooperacion - pagos;

        return Math.max(0, totalAnual);
    }
}
