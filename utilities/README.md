# utilities

Build-time Maven libraries that modules import as pom dependencies. They are the only code shared between modules and are not deployed.

| Project | Content |
| ------- | ------- |
| `rest-helper` | Payroll v1 DTO records and enums, the contract between modules; `base` and `rest` packages are empty for now |
| `exceptions` | Empty skeleton, pom only |
| `utils` | Empty skeleton, pom only |

Each project (`com.accounting:<artifact>:0.0.1-SNAPSHOT`, Java 17) has the root `com.accounting:accounting` as parent and is a module of the root reactor. No tests exist yet.

## Build

The utilities build with the rest of the reactor, from the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn clean verify
```

Add `-pl utilities/<project>` to build one project alone. Modules resolve the utilities from the same reactor; no `mvn install` is needed.

## Docs

- [HLD: Shared libraries](../docs/Target%20Architecture%20%28HLD%29/v1/System%20Overview.md#shared-libraries)
- [LLD: Utilities Overview](../docs/System%20Architecture%20%28LLD%29/utilities/00.%20Overview.md)
- [Code Conventions](../docs/Engineering%20Guide/01%20Conventions.md)
