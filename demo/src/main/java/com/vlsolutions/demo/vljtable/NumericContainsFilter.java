package com.vlsolutions.demo.vljtable;

import com.vlsolutions.swing.table.VLJTableFilter;

public final class NumericContainsFilter implements VLJTableFilter {

  private String filterText;

  public void setFilter(Object value) {
    String text = value == null ? "" : value.toString().trim();
    filterText = text.length() == 0 ? null : text;
  }

  public boolean accept(Object cellContent) {
    if (filterText == null) {
      return true;
    }
    return cellContent != null && cellContent.toString().indexOf(filterText) >= 0;
  }

  public void compile() {
  }

  public boolean isFiltering() {
    return filterText != null;
  }
}
