package com.vlsolutions.demo.vljtable;

import com.vlsolutions.swing.table.VLJTableFilter;

public final class BooleanTextFilter implements VLJTableFilter {

  private String filterText;

  public void setFilter(Object value) {
    String text = value == null ? "" : value.toString().trim().toLowerCase();
    filterText = text.length() == 0 ? null : text;
  }

  public boolean accept(Object cellContent) {
    if (filterText == null) {
      return true;
    }
    if (!(cellContent instanceof Boolean)) {
      return false;
    }

    boolean active = ((Boolean) cellContent).booleanValue();
    if (matchesTrueToken(filterText)) {
      return active;
    }
    if (matchesFalseToken(filterText)) {
      return !active;
    }

    return String.valueOf(active).indexOf(filterText) >= 0;
  }

  public void compile() {
  }

  public boolean isFiltering() {
    return filterText != null;
  }

  private boolean matchesTrueToken(String text) {
    return "true".indexOf(text) >= 0
        || "yes".indexOf(text) >= 0
        || "y".equals(text)
        || "1".equals(text);
  }

  private boolean matchesFalseToken(String text) {
    return "false".indexOf(text) >= 0
        || "no".indexOf(text) >= 0
        || "n".equals(text)
        || "0".equals(text);
  }
}
