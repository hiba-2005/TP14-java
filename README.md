# TP14 – CRUD avec DAO Générique (Java)

## 🎯 Objectif
Implémenter une architecture en couches (Bean, DAO, Service, Présentation) avec un **DAO générique** permettant les opérations **CRUD** en mémoire.

## 🧱 Architecture
- **Bean** : `Profile`, `Utilisateur` (implémentent `Identifiable`)
- **DAO** : `Dao<T>`, `ListDao<T>` (CRUD générique)
- **Service** : `ProfileService`, `UserService` (logique métier)
- **Présentation** : `TestApp` (tests console)

## 🔄 Fonctionnalités
- Create / Read / Update / Delete
- DAO générique (`T extends Identifiable`)
- Recherche métier (`findByProfile`)

## ▶️ Exécution
Lancer la classe :
```java
TestApp
