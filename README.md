Projet : Reconnaissance de chiffres manuscrits (3 et 5) avec Java et Weka
Réalisé par: Fares Ould Moussa 1TA2 Groupe2

Le but du projet est de :
- Lire une image de chiffre manuscrit (format 28x28 pixels)
- Transformer cette image en données numériques
- Utiliser ces données pour entraîner un modèle d’intelligence artificielle
- Prédire si une nouvelle image représente un 3 ou un 5

Le projet est divisé en plusieurs étapes simples :

1. Préparation des données
- Conversion des images en valeurs numériques (pixels)
- Chaque image devient une liste de 784 valeurs (28 x 28)
- Sauvegarde des données dans un fichier texte

2. Création du dataset Weka
- Transformation des données en format `.arff`
- Ce format est utilisé par Weka pour le machine learning

3. Entraînement des modèles
Deux modèles ont été utilisés :

- Naive Bayes
- Random Forest

Ces modèles apprennent à reconnaître les chiffres à partir des données.

4. Évaluation des modèles
Les modèles sont testés pour mesurer leur performance.

On obtient :
- le pourcentage de bonnes prédictions
- le pourcentage d’erreurs
- une matrice de confusion

5. Test sur une nouvelle image
Une nouvelle image est donnée au programme.

Elle est transformée en données, puis envoyée aux modèles pour obtenir une prédiction.

Résultat final
Le programme est capable de :
- lire une image de chiffre
- la transformer en données
- utiliser un modèle de machine learning
- prédire le chiffre (3 ou 5)

Résultats des modèles
- Naive Bayes : environ 90% de bonnes prédictions
- Random Forest : performances similaires ou légèrement meilleures

Technologies utilisées
- Java (Eclipse IDE)
- Weka (machine learning)
- Fichiers texte (.txt)
- Format ARFF

Ce que j’ai appris
Ce projet m’a permis d’apprendre :
- Les bases du machine learning
- Comment préparer des données pour l’IA
- Comment utiliser Weka en Java
- Comment structurer un petit projet complet
- Comment gérer les erreurs dans un environnement Java

Conclusion
Ce projet m’a permis de comprendre le fonctionnement général d’un système de reconnaissance d’images basé sur le machine learning.
Même si le projet est simple, il représente une première expérience complète dans le domaine de l’intelligence artificielle.
