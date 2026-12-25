# co2_calc

Command line program that calculates the CO2 emissions of international students for travelling to university and to their home country.

# Requirements
JDK 21, Apache Ant, Git and boyter/scc. The first build needs internet access to download the libraries.

# Build and run

    ant                              (clean, compile, test, mutation test, SpotBugs, metrics)
    java -jar build/co2_calc.jar     (start the program)

Single steps: `ant test`, `ant mutation`, `ant spotbugs`, `ant metrics`.

# Continuous integration
`Jenkinsfile` defines a pipeline that runs all steps. Jenkins checks the repository every 2 minutes and builds new commits.

# Results
* Unit tests: `reports/junit`
* Mutation tests: `reports/pitest/index.html`
* Bad smells: `reports/spotbugs.html`
* Metrics: `reports/metrics.txt`

A committed copy of these reports is in `results/`.

# Data sources
* Bus, train, flight: Umweltbundesamt (TREMOD), reference year 2024, g CO2e per passenger-km. The domestic flight value is used as an approximation for international flights.
* Cars: WLTP values of individual variants as listed by German dealers. Values differ by engine and trim.
* Car emissions are per vehicle (one person in the car).