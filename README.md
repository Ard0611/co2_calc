# co2_calc

CO2 emission calculator of international students' travel (university commute and trips home).

# Data sources
* Bus, train, flight: Umweltbundesamt (TREMOD), reference year 2024, g CO2e per passenger-km.
  The flight value (290) is for domestic flights, used here as an approximation for international ones.
* Cars: WLTP values of individual variants as listed by German dealers. They differ by engine and trim.
* Car emissions are per vehicle (one person in the car).
