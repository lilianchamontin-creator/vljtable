//@LICENSE@ 

package com.vlsolutions.swing.table;

import javax.swing.DefaultCellEditor;
import javax.swing.JTextField;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableModel;

/** This class is responsible for the management of filters (editing mainly)
 * on behalf of the VLTable.
 *
 * @author Lilian Chamontin, VLSolutions
 */
public class FilterColumnModel {
  
  protected int columns;  
  protected FilterCellEditor [] editors;
  protected TableModel model;
  
  public FilterColumnModel(TableModel model) {
    this.model = model;
    this.columns = model.getColumnCount();
    installDefaultFilters();
  }
  
  private void installDefaultFilters(){
    int cols = model.getColumnCount();
    editors = new FilterCellEditor[cols];
    for (int i=0; i < cols; i++){
      editors[i] = new DefaultFilterCellEditor();
    }
  }
  
  public void setFilterCellEditor(int column, FilterCellEditor editor){
    editors[column] = editor;
  }
  
  public FilterCellEditor getFilterCellEditor(int column){
    return editors[column];
  }
  
}
