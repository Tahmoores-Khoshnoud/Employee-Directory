# 3601_Assign2_Solution

A study **Java/JSP** web application packaged as a **Maven WAR** (no framework). 
Contains JSP views, servlets/controllers, and configuration (XML/JSON/props).

## Tech
- Java (tested with 11+)  
- Maven  
- JSP/Servlets  
- WAR deployment (Tomcat/WildFly/other Java EE server)

## Project layout
- `src/main/java` – Java sources (servlets, services, utils)
- `src/main/webapp` – JSPs, static assets, `WEB-INF/` and `web.xml`
- `src/main/resources` – configs (`*.properties`, `log4j2.xml`)
- `pom.xml` – Maven build (WAR packaging)
- `target/` – build outputs (ignored by Git)

## Build
```bash
mvn clean package
```
This produces `target/assign2-0.0.1.war` (name may vary by POM).

## Run (Tomcat example)
1. Copy the WAR to `TOMCAT_HOME/webapps/` (or deploy via Tomcat Manager).  
2. Start Tomcat, then open:
```
http://localhost:8080/assign2
```
_If your server expects a different context path, adjust accordingly._

## Run (WildFly example)
1. Start WildFly.  
2. Deploy the WAR via Admin Console or CLI (`jboss-cli.sh --connect --command="deploy target/assign2-0.0.1.war"`).  
3. Open the app on your WildFly host/port and context path.

## Development notes
- Do **not** commit secrets (DB credentials, API keys). Use env-specific props (e.g., `application-local.properties`) and keep them ignored.
- Logs are configured via `src/main/resources/log4j2.xml`.

## License
MIT — see [`LICENSE`](LICENSE).

## Author
Seyed Tahmoores Khoshnoud Moghadam
