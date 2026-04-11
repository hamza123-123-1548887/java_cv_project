package IHM.Adapter;

import IHM.Database.EtudiantImplementation;
import javax.swing.table.AbstractTableModel;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;

public class EtudiantTableModel extends AbstractTableModel {
    ResultSetMetaData rsmd = null;
    public ArrayList<Object[]> data = new ArrayList<Object[]>();

    public EtudiantTableModel(ResultSet rs, EtudiantImplementation et) throws SQLException {
        rsmd = rs.getMetaData();
        while(rs.next()){
            Object[] ligne = new Object[rsmd.getColumnCount()];
            for (int i = 0; i < rsmd.getColumnCount(); i++) {
                ligne[i] = rs.getObject(i + 1);
            }
            data.add(ligne);
        }
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        try {
            return rsmd.getColumnCount();
        } catch (SQLException e) {
            return 0;
        }
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data.get(rowIndex)[columnIndex];
    }

    @Override
    public String getColumnName(int column) {
        try {
            return rsmd.getColumnName(column + 1);
        } catch (SQLException e) {
            return "Colonne " + (column + 1);
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        try {
            return rsmd.getColumnName(columnIndex + 1).equalsIgnoreCase("Moyenne");
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        data.get(rowIndex)[columnIndex] = aValue;
        fireTableCellUpdated(rowIndex, columnIndex);
    }
}