//@LICENSE@ 

package com.vlsolutions.swing.table;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import javax.swing.DefaultCellEditor;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;

/** Default implementation of a Filter cell editor : works only with String content, as it uses
 * a JTextField as input.
 * 
 *
 * @author Lilian Chamontin, VLSolutions
 */
public class DefaultFilterCellEditor extends JTextField implements FilterCellEditor, DocumentListener {
  
  public DefaultFilterCellEditor() {
    getDocument().addDocumentListener(this);    
  }
  public void insertUpdate(DocumentEvent e){
    changed(e);
  }
  public void changedUpdate(DocumentEvent e){
    changed(e);
  }
  public void removeUpdate(DocumentEvent e){
    changed(e);
  }
  private void changed(DocumentEvent e){
     firePropertyChange(getFilterChangePropertyName(), null, getText());
  }
  
  public Object getValue(){
    return getText();
  }
  
  public void setValue(Object value){
     if (value == null){
       setText("");
     } else {
       setText(value.toString());
     }
  }

  public String getFilterChangePropertyName() {
    return "FilterContent";
  }

  
}