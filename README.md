# banque-service

Une application Spring Boot exposant une API GraphQL pour gérer des comptes bancaires et leurs transactions.

![img.png](img.png)

![img_1.png](img_1.png)

![img_2.png](img_2.png)

![img_3.png](img_3.png)

## Présentation
Ce projet fournit :
- Entité `Compte` (id, solde, dateCreation, type)
- Entité `Transaction` (id, montant, date, type, compte)
- Repositories JPA pour `Compte` et `Transaction`
- Contrôleur GraphQL `CompteControllerGraphQL` exposant les `Query` et `Mutation` définies dans le schéma GraphQL
- Gestionnaire d'erreurs GraphQL personnalisé
- Schéma GraphQL en SDL dans `src/main/resources/graphql/schema.graphqls`
- Base de données en mémoire H2 configurée pour le développement

## Prérequis
- JDK 17
- Maven (le projet inclut le wrapper `mvnw.cmd` pour Windows)
- Windows PowerShell (si vous suivez les commandes ci-dessous)

## Build et exécution (PowerShell)
Depuis la racine du projet :

# Utiliser le wrapper Maven fourni
./mvnw.cmd -DskipTests package ; ./mvnw.cmd spring-boot:run ou pour compiler seulement :

./mvnw.cmd -DskipTests package

L'application démarre par défaut sur le port `8082`.

## Endpoints utiles
- GraphiQL (UI pour tester GraphQL) : http://localhost:8082/graphiql
- Console H2 : http://localhost:8082/h2-console (JDBC URL : `jdbc:h2:mem:banque`, username `sa`, password vide)

## Schéma GraphQL
Le schéma SDL se trouve dans `src/main/resources/graphql/schema.graphqls` et expose les opérations suivantes :
- Query:
  - `allComptes` : liste des comptes
  - `compteById(id: ID)` : récupérer un compte par id
  - `totalSolde` : statistiques globales des comptes
  - `compteTransactions(id: ID)` : transactions d'un compte
  - `allTransactions` : toutes les transactions
  - `transactionStats` : statistiques globales des transactions
- Mutation:
  - `saveCompte(compte: CompteRequest)` : ajouter/modifier un compte
  - `addTransaction(transaction: TransactionRequest)` : ajouter une transaction à un compte

## Exemples GraphQL
- Récupérer tous les comptes :

query {
  allComptes {
    id
    solde
    dateCreation
    type
  }
}

- Ajouter un compte :

mutation {
  saveCompte(compte: { solde: 1500.0, dateCreation: "2024-11-18", type: COURANT }) {
    id
    solde
    type
  }
}

- Ajouter une transaction :

mutation {
  addTransaction(transaction: { compteId: 1, montant: 500.0, date: "2024-11-18", type: DEPOT }) {
    id
    montant
    type
    compte { id }
  }
}

- Statistiques transactions :

query {
  transactionStats {
    count
    sumDepots
    sumRetraits
  }
}

## Structure du projet
- `src/main/java/com/example/banqueservice/entities` : entités JPA (`Compte`, `Transaction`, `TypeCompte`, `TypeTransaction`)
- `src/main/java/com/example/banqueservice/repositories` : interfaces `CompteRepository`, `TransactionRepository`
- `src/main/java/com/example/banqueservice/controllers` : `CompteControllerGraphQL`
- `src/main/java/com/example/banqueservice/exception` : handler d'exceptions GraphQL
- `src/main/resources/graphql/schema.graphqls` : fichier SDL
- `src/main/resources/application.properties` : configuration

## Tests
Le projet contient les dépendances de test Spring Boot et Spring GraphQL. Vous pouvez ajouter des tests d'intégration dans `src/test/java` pour valider les résolveurs GraphQL.

## Prochaines améliorations suggérées
- Ajouter validation des entrées (Bean Validation) pour `CompteRequest` et `TransactionRequest`
- Ajouter DTOs spécifiques pour les mutations afin d'éviter d'exposer l'entité JPA directement
- Ajouter tests d'intégration GraphQL automatisés
- Gérer les transactions ACID au niveau service si nécessaire (annoter les méthodes critiques avec `@Transactional`)


