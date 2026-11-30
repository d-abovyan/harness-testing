# utilities

Build-time Maven libraries that modules import as pom dependencies. They are the only code shared between modules and are not deployed.

| Project | Content |
| ------- | ------- |
| `rest-helper` | Payroll v1 DTO records and enums, the REST contract between modules; `base` and `rest` packages are empty for now |
| `exceptions` | Empty skeleton, pom only |
| `utils` | Empty skeleton, pom only |

Each project is standalone (`com.accounting:<artifact>:0.0.1-SNAPSHOT`, Java 17). There is no aggregator pom. No tests exist yet.

## Build

From the repository root:

```bash
JAVA_HOME=$(/usr/libexec/java_home -v 17) mvn -f utilities/<project>/pom.xml clean verify
```

## Docs

- [HLD: Shared libraries](../docs/Target%20Architecture%20%28HLD%29/v1/System%20Overview.md#shared-libraries)
- [LLD: Utilities Overview](../docs/System%20Architecture%20%28LLD%29/utilities/00.%20Overview.md)
- [Code Conventions](../docs/Engineering%20Guide/01%20Conventions.md)
