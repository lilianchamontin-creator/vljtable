# VLJTable

VLJTable is a Swing `JTable` extension that adds filtering and sorting features.

This repository continues the historical VLJTable codebase with a Maven-based build while preserving the original package names and source layout.

## Build

The project is validated with Java 17 and Maven.

```bash
JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.0.1.jdk/Contents/Home mvn clean package
```

Generated outputs:
- jar: `target/vljtable-1.1.jar`
- API docs: `target/site/apidocs/index.html`

## Project Layout

- `src/`: main library sources and packaged resources
- `demo/`: standalone Swing demo application for exercising filtering and sorting behavior

## Documentation

- API documentation is generated with Maven Javadoc.
- The demo can be launched from the repository root with `./start-demo.sh`.

## License

VLJTable is distributed under the GNU Lesser General Public License v2.1 or later. See [LICENSE](LICENSE).

## Historical Notes

- This repository was reconstructed from historical working copies in order to resume development from a clean baseline.
- The current baseline keeps the original package structure and bundled image resources.
