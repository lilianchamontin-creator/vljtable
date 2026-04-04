package com.vlsolutions.demo.vljtable;

import com.vlsolutions.swing.table.FilterModel;
import com.vlsolutions.swing.table.VLJTable;
import com.vlsolutions.swing.table.filters.ContainsFilter;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolBar;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

public final class VLJTableDemoFrame extends JFrame {

  private final DemoTableModel baseModel;
  private final VLJTable table;
  private final JLabel statusLabel;

  public VLJTableDemoFrame() {
    super("VLJTable Demo");
    this.baseModel = DemoData.createTableModel();
    this.table = createTable();
    this.statusLabel = new JLabel();
    JScrollPane scrollPane = new JScrollPane(table);

    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new BorderLayout(12, 12));
    setPreferredSize(new Dimension(1080, 620));

    add(buildToolbar(), BorderLayout.NORTH);
    add(scrollPane, BorderLayout.CENTER);
    add(buildStatusBar(), BorderLayout.SOUTH);

    table.setFilterHeaderVisible(true, false);

    updateStatus();
    pack();
    setLocationByPlatform(true);
  }

  private VLJTable createTable() {
    VLJTable vljTable = new VLJTable();
    vljTable.setModel(baseModel);
    vljTable.setFilteringEnabled(true);
    vljTable.setSortEnabled(true);
    vljTable.setPopUpSelectorEnabled(true);
    vljTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    vljTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    vljTable.setRowHeight(24);
    vljTable.setFillsViewportHeight(true);

    vljTable.installFilter(DemoColumns.NAME, new ContainsFilter(true));
    vljTable.installFilter(DemoColumns.TEAM, new ContainsFilter(true));
    vljTable.installFilter(DemoColumns.REGION, new ContainsFilter(true));
    vljTable.installFilter(DemoColumns.STATUS, new ContainsFilter(true));
    vljTable.installFilter(DemoColumns.SCORE, new NumericContainsFilter());
    vljTable.installFilter(DemoColumns.ACTIVE, new BooleanTextFilter());

    vljTable.getColumnModel().getColumn(DemoColumns.ID).setPreferredWidth(70);
    vljTable.getColumnModel().getColumn(DemoColumns.NAME).setPreferredWidth(180);
    vljTable.getColumnModel().getColumn(DemoColumns.TEAM).setPreferredWidth(150);
    vljTable.getColumnModel().getColumn(DemoColumns.REGION).setPreferredWidth(110);
    vljTable.getColumnModel().getColumn(DemoColumns.STATUS).setPreferredWidth(120);
    vljTable.getColumnModel().getColumn(DemoColumns.SCORE).setPreferredWidth(90);
    vljTable.getColumnModel().getColumn(DemoColumns.ACTIVE).setPreferredWidth(80);

    vljTable.getModel().addTableModelListener(new TableModelListener() {
      public void tableChanged(TableModelEvent e) {
        updateStatus();
      }
    });

    return vljTable;
  }

  private JToolBar buildToolbar() {
    JToolBar toolbar = new JToolBar();
    toolbar.setFloatable(false);
    toolbar.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

    JCheckBox filtersToggle = new JCheckBox("Filter Header", true);
    filtersToggle.addActionListener(e -> table.setFilterHeaderVisible(filtersToggle.isSelected(), false));

    JCheckBox sortingToggle = new JCheckBox("Sorting", true);
    sortingToggle.addActionListener(e -> {
      table.setSortEnabled(sortingToggle.isSelected());
      updateStatus();
    });

    JCheckBox popupToggle = new JCheckBox("Popup Selector", true);
    popupToggle.addActionListener(e -> table.setPopUpSelectorEnabled(popupToggle.isSelected()));

    toolbar.add(filtersToggle);
    toolbar.addSeparator();
    toolbar.add(sortingToggle);
    toolbar.addSeparator();
    toolbar.add(popupToggle);
    toolbar.addSeparator();
    toolbar.add(new JLabel("Try header clicks to sort, or type in the filter row to narrow results."));

    return toolbar;
  }

  private JPanel buildStatusBar() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
    statusLabel.setHorizontalAlignment(SwingConstants.LEFT);
    panel.add(statusLabel, BorderLayout.WEST);
    return panel;
  }

  private void updateStatus() {
    FilterModel filterModel = (FilterModel) table.getModel();
    int visibleRows = filterModel.getRowCount();
    int totalRows = baseModel.getRowCount();
    int selectedRow = table.getSelectedRow();
    String selectionText = selectedRow >= 0
        ? " Selected: " + table.getValueAt(selectedRow, DemoColumns.NAME)
        : " No row selected.";
    statusLabel.setText("Visible rows: " + visibleRows + " / " + totalRows + "." + selectionText);
  }
}
