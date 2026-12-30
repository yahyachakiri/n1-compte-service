# Activité pratique N°1 : micro-service de comptes bancaires

Yahya CHAKIRI, Master II-BDCC, ENSET Mohammedia

Le micro-service gère des comptes bancaires avec trois API : REST, Spring Data REST et GraphQL.

```text
/api/comptes --> CompteRestController ----+
                                          +--> CompteService --> CompteRepository --> H2
/graphql ------> CompteGraphQLController -+     (CompteMapper)          ^
                                                                        |
/data/comptes -> Spring Data REST --------------------------------------+
```

| Étape demandée | Code |
|---|---|
| 1. Projet Spring Boot | `pom.xml` |
| 2. Entité JPA | `entities/Compte.java` |
| 3. Repository Spring Data | `repositories/CompteRepository.java` |
| 4. Tests de la couche DAO | `CompteRepositoryTest.java` |
| 5. Web service REST | `web/CompteRestController.java` |
| 6. Client REST | `postman/compte-service.postman_collection.json` |
| 7. Documentation Swagger | springdoc 2.8.13, `/swagger-ui.html` |
| 8. Spring Data REST et projection | `CompteRepository.java`, `entities/CompteResume.java` |
| 9. DTOs et mapper | `dto/`, `mappers/CompteMapper.java` |
| 10. Couche service | `service/CompteService.java` |
| 11. GraphQL | `graphql/schema.graphqls`, `web/CompteGraphQLController.java` |

Technologies : Java 21, Spring Boot 3.5, Spring Data JPA, H2, Lombok.

## Lancer

Avec Java 21 et Maven :

```bash
mvn spring-boot:run
```

| Adresse | Contenu |
|---|---|
| http://localhost:8080/swagger-ui.html | Documentation Swagger |
| http://localhost:8080/graphiql | Client GraphQL |
| http://localhost:8080/data/comptes?projection=resume | Projection Spring Data REST |
| http://localhost:8080/h2-console | Base H2 (URL JDBC `jdbc:h2:mem:comptes`, utilisateur `sa`, sans mot de passe) |

## Essayer l'API REST

Importer la collection du dossier `postman` dans Postman et lancer les requêtes dans l'ordre, ou utiliser curl :

```bash
curl http://localhost:8080/api/comptes
curl -X POST http://localhost:8080/api/comptes -H "Content-Type: application/json" \
  -d '{"solde": 500, "type": "EPARGNE", "devise": "MAD"}'
```

## Essayer GraphQL

```graphql
mutation {
  creerCompte(compte: {solde: 250.5, type: COURANT, devise: "MAD"}) {
    id
    dateCreation
  }
}
```

## Tests

```bash
mvn test
```
