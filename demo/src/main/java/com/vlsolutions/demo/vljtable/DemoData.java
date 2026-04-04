package com.vlsolutions.demo.vljtable;

public final class DemoData {

  private static final Object[] COLUMNS = {
      "ID", "Name", "Team", "Region", "Status", "Score", "Active"
  };

  private static final Object[][] ROWS = {
      {"A-100", "Alice Martin", "Platform", "France", "Ready", Integer.valueOf(91), Boolean.TRUE},
      {"A-104", "Bernard Simon", "Platform", "France", "Blocked", Integer.valueOf(67), Boolean.FALSE},
      {"B-210", "Carla Ruiz", "Support", "Spain", "Review", Integer.valueOf(83), Boolean.TRUE},
      {"B-218", "Daniel Perez", "Support", "Spain", "Ready", Integer.valueOf(76), Boolean.TRUE},
      {"C-311", "Elena Rossi", "QA", "Italy", "Review", Integer.valueOf(88), Boolean.TRUE},
      {"C-319", "Fabio Morel", "QA", "France", "Blocked", Integer.valueOf(61), Boolean.FALSE},
      {"D-402", "Greta Klein", "Sales", "Germany", "Ready", Integer.valueOf(94), Boolean.TRUE},
      {"D-417", "Hugo Laurent", "Sales", "France", "Ready", Integer.valueOf(80), Boolean.TRUE},
      {"E-508", "Ines Dubois", "Operations", "France", "Investigating", Integer.valueOf(72), Boolean.TRUE},
      {"E-514", "Jonas Meyer", "Operations", "Germany", "Ready", Integer.valueOf(79), Boolean.FALSE},
      {"F-620", "Klara Novak", "Finance", "Poland", "Review", Integer.valueOf(85), Boolean.TRUE},
      {"F-628", "Leo Bernard", "Finance", "France", "Ready", Integer.valueOf(90), Boolean.TRUE},
      {"G-701", "Marta Silva", "Logistics", "Portugal", "Blocked", Integer.valueOf(63), Boolean.FALSE},
      {"G-719", "Nora Jensen", "Logistics", "Denmark", "Ready", Integer.valueOf(82), Boolean.TRUE},
      {"H-804", "Omar Haddad", "Engineering", "Morocco", "Investigating", Integer.valueOf(74), Boolean.TRUE},
      {"H-812", "Paula Costa", "Engineering", "Portugal", "Ready", Integer.valueOf(96), Boolean.TRUE},
      {"I-905", "Quentin Leroy", "Design", "France", "Review", Integer.valueOf(77), Boolean.TRUE},
      {"I-913", "Rita Muller", "Design", "Germany", "Ready", Integer.valueOf(87), Boolean.TRUE},
      {"J-1002", "Sofia Ivanova", "Research", "Bulgaria", "Blocked", Integer.valueOf(69), Boolean.FALSE},
      {"J-1018", "Theo Marchand", "Research", "France", "Ready", Integer.valueOf(92), Boolean.TRUE}
  };

  private DemoData() {
  }

  public static DemoTableModel createTableModel() {
    return new DemoTableModel(ROWS, COLUMNS);
  }
}
