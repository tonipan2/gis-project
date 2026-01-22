In the folder esri is the Java application

In the esri_state_population.sql file is the database

To check if the functionality of the application you can run the following queries:

  POST http://localhost:8080/data/fetch
  
  GET http://localhost:8080/states_data/fetchAll
  
  GET http://localhost:8080/states_data/search?stateName=California
