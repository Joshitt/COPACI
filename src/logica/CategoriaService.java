package logica;

import modelos.Ciudadano;

public class CategoriaService {

    // ============================================================
    //   Determinar categoría automáticamente (si aplica)
    // ============================================================
    public String determinarCategoria(Ciudadano c) {

        int edad = java.time.LocalDate.now().getYear()
                - c.getFechaNacimiento().toLocalDate().getYear();

        // Ejemplos de reglas — puedes ajustarlas:
        if (edad < 25 && "estudiante".equalsIgnoreCase(c.getCategoria())) {
            return "estudiante";
        }

        if ("madre_soltera".equalsIgnoreCase(c.getCategoria())) {
            return "madre_soltera";
        }

        return "normal"; // categoría por defecto
    }

    // ============================================================
    //   Validar categoría
    // ============================================================
    public boolean esCategoriaValida(String categoria) {
        return categoria.equals("normal")
                || categoria.equals("estudiante")
                || categoria.equals("madre_soltera");
    }

    // ============================================================
    //   Asignar categoría a un ciudadano
    // ============================================================
    public void asignarCategoria(Ciudadano ciudadano, String categoria) throws Exception {

        if (!esCategoriaValida(categoria)) {
            throw new Exception("Categoría inválida: " + categoria);
        }

        ciudadano.setCategoria(categoria);
    }
}
