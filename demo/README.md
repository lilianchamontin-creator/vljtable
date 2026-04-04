# VLJTable Demo

Standalone Swing demo application for exercising `VLJTable` features without modifying the core library sources.

## Run

From the `vljtable` repository root:

```bash
./start-demo.sh
```

Equivalent Maven commands:

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.0.1.jdk/Contents/Home \
mvn -q -f pom.xml install -DskipTests

JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.0.1.jdk/Contents/Home \
mvn -q -f demo/pom.xml exec:java
```

The launcher demonstrates:
- filter header toggling
- typed filters on text, numeric, and boolean columns
- sortable headers
- popup selector keyboard navigation
- live row-count feedback
