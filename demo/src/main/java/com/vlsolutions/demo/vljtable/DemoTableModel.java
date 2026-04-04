package com.vlsolutions.demo.vljtable;

import javax.swing.table.DefaultTableModel;

public final class DemoTableModel extends DefaultTableModel {

  public DemoTableModel(Object[][] data, Object[] columnNames) {
    super(data, columnNames);
  }

  public Class<?> getColumnClass(int columnIndex) {
    switch (columnIndex) {
      case DemoColumns.SCORE:
        return Integer.class;
      case DemoColumns.ACTIVE:
        return Boolean.class;
      default:
        return String.class;
    }
  }

  public boolean isCellEditable(int row, int column) {
    return false;
  }
}
