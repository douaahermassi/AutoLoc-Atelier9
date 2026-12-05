# Atelier 9 : DTO, Validator, Keywords & JPQL

## Travail réalisé
- Étape 1 : configuration Maven (MapStruct, Validation)
- Étape 2 : DTO sous forme de records
- Étape 3 : VehiculeMapper
- Étape 4 : service et contrôleur avec DTO
- Étape 5 : validation et GlobalExceptionHandler
- Étape 6 : méthodes Keywords K1 à K10
- Étape 7 : requêtes JPQL J1 à J8



## Réponses aux questions

**Question 1.** L'id est généré par la base et le statut est fixé par le serveur
(DISPONIBLE à la création). Le client ne doit pas les imposer, mais il peut les lire.

**Question 2.** L'agence et les équipements sont chargés en LAZY. La conversion doit se faire
tant que la session Hibernate est ouverte, donc dans la méthode @Transactional.
Dans le contrôleur, on aurait une LazyInitializationException.

**Question 3.** Le DTO représente les données reçues par l'API. Les erreurs sont détectées
avant le service et l'entité reste indépendante de la couche web.

## J7
La requête avec JOIN FETCH charge le véhicule, son agence et ses équipements
en une seule requête SQL, au lieu de plusieurs.