## Automatisation sous Selenium
### Initialisation du projet avec Maven
``` bash
java --version
mvn --version
```
- Structuration du projet: 
ctrl+shift+P --> create java project --> maven quick start --> version --> groupid et artefactid

- Installer Selenium: 
ctrl+shift+P --> maven: add dependancy --> java-selenium --> choisir dependance officielle selenium java

- Commandes d'executions
``` bash
mvn test 
mvn test -Dtest=loginTest
mvn test -Dgroups=smoke
mvn surefire-report:report
mvn clean compile
```

### Configuration BDD avec Cucumber
### Initialisation du projet avec Maven

- Structuration du projet : 
ctrl+shift+P --> maven --> more --> cucumber archetype --> groupid et artefactid

- Installer Selenium: 
ctrl+shift+P --> maven: add dependancy --> java-selenium --> choisir dependance officielle selenium java

- Ajout de l'extension Cucumber
``` text
Une fois on a ajoute l'extension dans le projet avec le profile, dans Glue on ajoute le chemin **/steps/*.java

```

- Commandes d'execution
``` bash
mvn test
mvn test -D cucumber.features="src/test/resources/com/example/login.feature"
mvn test -D cucumber.filter.tags="@smoke"
```