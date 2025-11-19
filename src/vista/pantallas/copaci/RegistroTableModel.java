/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import modelos.RegistroAnual;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class RegistroTableModel extends AbstractTableModel {

    private final String[] columnas = {
            "Año", "E", "F", "M", "A", "M", "J", "J", "A", "S", "O", "N", "D",
            "I", "II", "III", "IV",
            "Castillo", "Música", "Otras",
            "Carros", "Gamino"
    };

    private List<RegistroAnual> registros = new ArrayList<>();

    // -------------------------
    // SET / GET
    // -------------------------
    public void setRegistros(List<RegistroAnual> lista) {
        this.registros = lista;
        fireTableDataChanged();
    }

    public List<RegistroAnual> getRegistros() {
        return registros;
    }

    // -------------------------
    // TABLA
    // -------------------------
    @Override
    public int getRowCount() {
        return registros.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnas[col];
    }

    @Override
    public Object getValueAt(int row, int col) {

        RegistroAnual r = registros.get(row);

        switch (col) {
            case 0: return r.getAnio();

            // Faenas
            case 1: return r.isFaena_e();
            case 2: return r.isFaena_f();
            case 3: return r.isFaena_m1();
            case 4: return r.isFaena_a();
            case 5: return r.isFaena_m2();
            case 6: return r.isFaena_j1();
            case 7: return r.isFaena_j2();
            case 8: return r.isFaena_a2();
            case 9: return r.isFaena_s();
            case 10: return r.isFaena_o();
            case 11: return r.isFaena_n();
            case 12: return r.isFaena_d();

            // Asambleas
            case 13: return r.isAsamblea_i();
            case 14: return r.isAsamblea_ii();
            case 15: return r.isAsamblea_iii();
            case 16: return r.isAsamblea_iv();

            // Cooperaciones
            case 17: return r.isCooperacion_castillo();
            case 18: return r.isCooperacion_musica();
            case 19: return r.isCooperacion_otras();

            // Carros y gamino
            case 20: return r.getCarros();
            case 21: return r.isGamino();
        }

        return null;
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return col != 0; // Año no editable
    }

    @Override
    public void setValueAt(Object value, int row, int col) {

        RegistroAnual r = registros.get(row);

        switch (col) {

            // Faenas
            case 1: r.setFaena_e((boolean) value); break;
            case 2: r.setFaena_f((boolean) value); break;
            case 3: r.setFaena_m1((boolean) value); break;
            case 4: r.setFaena_a((boolean) value); break;
            case 5: r.setFaena_m2((boolean) value); break;
            case 6: r.setFaena_j1((boolean) value); break;
            case 7: r.setFaena_j2((boolean) value); break;
            case 8: r.setFaena_a2((boolean) value); break;
            case 9: r.setFaena_s((boolean) value); break;
            case 10: r.setFaena_o((boolean) value); break;
            case 11: r.setFaena_n((boolean) value); break;
            case 12: r.setFaena_d((boolean) value); break;

            // Asambleas
            case 13: r.setAsamblea_i((boolean) value); break;
            case 14: r.setAsamblea_ii((boolean) value); break;
            case 15: r.setAsamblea_iii((boolean) value); break;
            case 16: r.setAsamblea_iv((boolean) value); break;

            // Cooperaciones
            case 17: r.setCooperacion_castillo((boolean) value); break;
            case 18: r.setCooperacion_musica((boolean) value); break;
            case 19: r.setCooperacion_otras((boolean) value); break;

            // Carros
            case 20:
                try {
                    r.setCarros(Integer.parseInt(value.toString()));
                } catch (Exception e) {
                    r.setCarros(0);
                }
                break;

            // Gamino
            case 21: r.setGamino((boolean) value); break;
        }

        fireTableCellUpdated(row, col);
    }
}
