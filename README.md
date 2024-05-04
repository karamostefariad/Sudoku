# Sudoku
Ce Sudoku a été développé dans le cadre de la 
[SAÉ2.01 "Développement d’une application"](http://www.iut-fbleau.fr/sitebp/pt21/21_2022/STCL6EZD72IDTX73.php).

## Compilation
Utilisez la commande suivante pour compiler le programme :
```bash
make
```

## Lancement
### Méthode n°1 : Création d'une grille de Sudoku
Une fois la [compilation du programme](#compilation) faite, utilisez la commande suivante pour lancer le programme de création d'une grille de Sudoku :
```bash
make create
```

### Méthode n°2 : Résolution d'une grille de Sudoku
Une fois la [compilation du programme](#compilation) faite, utilisez la commande suivante pour lancer le programme de résolution d'une grille de Sudoku :
```bash
make play
```

# Documentation
La documentation du programme est généré à l'aide de JavaDoc. Elle est disponible dans le dossier `doc/`
et peut être consultée en ouvrant le fichier `index.html` dans un navigateur web.
Utilisez la commande suivante pour générer la documentation :
```bash
make doc
```

Puis utilisez celle-ci pour ouvrir automatiquement `index.html` dans le navigateur firefox :
```bash
make seedoc
```

## Utilisation
### Import/export de fichier grille (`.gri`)
#### Importer une grille
##### Méthode n°1 : Depuis le programme de création d'une grille
Lors du [lancement du programme de création d'une grille de Sudoku](#lancement),
cliquez sur le bouton "Importer une grille", une fenêtre s'ouvrira et vous devez choisir une grille dans le dossier `Grille` ou alors changer de répertoire pour charger une de vos grilles.

##### Méthode n°2 : Depuis le programme de résolution d'une grille
Lors du [lancement du programme de résolution d'une grille de Sudoku](#lancement), une fenêtre s'ouvrira et vous devez choisir une grille dans le dossier `Grille` ou alors changer de répertoire pour charger une de vos grilles.

#### Exporter une grille de Sudoku 
Depuis la page d'édition du Sudoku, cliquez sur le bouton "Sauvegarder" pour exporter la grille du Sudoku vers un fichier `.gri` (ℹ️ pas besoin de préciser la nature du fichier, le programme le fait pour vous !).

### Algorithmes de résolution de Sudoku avec la technique de la récursivité et du backtracking
Si on choisi de résoudre le Sudoku avec la méthode automatique, le Sudoku sera résolu avec méthode de résolution ci-dessous.

#### Méthode de résolution :
La méthode de résolution implémentée dans ce projet utilise la récursivité et le backtracking pour trouver la solution au Sudoku. Voici comment elle fonctionne :

1. **Choix initial de la case :** La résolution commence en choisissant une case vide dans la grille. Si toutes les cases sont remplies, cela signifie que la grille est résolue.

2. **Tentative des chiffres :** Pour la case choisie, on tente de placer un chiffre valide (de 1 à 9). On vérifie si ce chiffre respecte les règles du Sudoku : il ne doit pas déjà exister dans la même ligne, la même colonne ou la même région de 3x3.

3. **Répétition récursive :** Si le chiffre choisi respecte les règles, on passe à la case suivante et on répète le processus récursivement.

4. **Backtracking :** Si aucun chiffre valide ne peut être placé dans la case choisie, on effectue un backtracking en revenant en arrière pour modifier le chiffre précédemment choisi dans une case antérieure.

5. **Répétition jusqu'à la solution :** On répète ces étapes jusqu'à ce que toutes les cases soient remplies avec des chiffres valides, résolvant ainsi la grille de Sudoku.

### Avantages du backtracking :

- Le backtracking permet d'explorer toutes les combinaisons possibles de chiffres pour chaque case, en effectuant des choix et en revenant en arrière lorsque ces choix mènent à une impasse.
- Cela garantit une recherche exhaustive de la solution, assurant ainsi la résolution correcte du Sudoku.

### Algorigramme
![Algorigramme de l'algorithme de résolution automatique](img/algorigramme.png)

## Crédits
-   Code :
    - Riad Kara-mostefa (@kara-mosr)
    - Matéo Siuda (@siuda)