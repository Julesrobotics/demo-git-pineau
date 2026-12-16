etap3 - pred
16/12/2026 14:33:43
deplacer le main vers la feature
historique apres la fusion
* 9fe7e34 (HEAD -> main, feature-a) Ajout d'une ligne sur feature-a
* 1e69eca Premier commit
etape 4 - explication
on a pas avancer sur le main. git a alors transferer le main a la branch 
etape 6
nombre parent : 2
parent 76f1355bd813638cb7850238537ac76c84c9eebe - main
parent 22fd8e93bb25695671454386fc1d5bb4f245ab6a - feature b
Etape 7 - Historique apres la fusion
*   1f29dc4 (HEAD -> main) Merge branch 'feature-b'
|\  
| * 22fd8e9 (feature-b) Ajout d'une ligne sur feature-b
* | 76f1355 ajout d'un autre fichier sur le main
|/  
* 9fe7e34 (feature-a) Ajout d'une ligne sur feature-a
* 1e69eca Premier commit
Etape 9 - Conflit de fusion
<<<<<<< HEAD
Premiere ligne - modification main
=======
Premiere ligne - modif feature C
>>>>>>> feature-c
Etape 11 historique
Le graphe contient deux commits de fusion.
Le premier correspond à la fusion de feature-b.
Le second correspond à la résolution du conflit avec feature-c.
Chaque commit de fusion possède deux parents.*   969373e (HEAD -> main) resolution confliti
|\  
| * 71d73b3 (feature-c) modif feature c
* | 1a11d62 modif 1er ligne main
|/  
*   1f29dc4 Merge branch 'feature-b'
|\  
| * 22fd8e9 (feature-b) Ajout d'une ligne sur feature-b
* | 76f1355 ajout d'un autre fichier sur le main
|/  
* 9fe7e34 (feature-a) Ajout d'une ligne sur feature-a
* 1e69eca Premier commit
