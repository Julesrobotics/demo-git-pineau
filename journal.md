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


tp5 - Git distant avec GitHub
Etape 3 - Prediction
Je pensais obtenir [main], car c'est le nom de ma branche.origin	git@github.com:Julesrobotics/demo-git-pineau.git (fetch)
origin	git@github.com:Julesrobotics/demo-git-pineau.git (push)
  feature-a 9fe7e34 Ajout d'une ligne sur feature-a
  feature-b 22fd8e9 Ajout d'une ligne sur feature-b
  feature-c 71d73b3 modif feature c
* main      8eef4c8 [origin/main] Final TP4
j'avais faux, c'était : origin/main
Etape 7 - Prediction
16/12/2026 17:52:20
Je pense que git pull va creer un commit de fusion.
From github.com:Julesrobotics/demo-git-pineau
   f800734..1127ecb  main       -> origin/main
Updating f800734..1127ecb
Fast-forward
 README.md | 1 +
 1 file changed, 1 insertion(+)
j'avais tord, Git effectue une avance rapide car la branche n'a pas de diverge avec la branche distante

Etape 8 - Prediction
Je pense que main et origin/main vont avancer vers le nouveau commit apres git fetch.* 81030fe Update README.md
* 1127ecb Update README.md
* f800734 Ajout du README
* 8eef4c8 Final TP4
*   969373e resolution confliti
|\  
| * 71d73b3 modif feature c
* | 1a11d62 modif 1er ligne main
|/  
*   1f29dc4 Merge branch 'feature-b'
|\  
| * 22fd8e9 Ajout d'une ligne sur feature-b
* | 76f1355 ajout d'un autre fichier sur le main
|/  
* 9fe7e34 Ajout d'une ligne sur feature-a
* 1e69eca Premier commit
etpae 11 
To github.com:Julesrobotics/demo-git-pineau.git
 ! [rejected]        main -> main (non-fast-forward)
error: failed to push some refs to 'github.com:Julesrobotics/demo-git-pineau.git'
hint: Updates were rejected because the tip of your current branch is behind
hint: its remote counterpart. If you want to integrate the remote changes,
hint: use 'git pull' before pushing again.
hint: See the 'Note about fast-forwards' in 'git push --help' for details.
etape 13
17/12/2026 08:47:09
push refuser car B a fait un nouveau commit que A ne connait pas
To github.com:Julesrobotics/demo-git-pineau.git
 ! [rejected]        main -> main (stale info)
error: failed to push some refs to 'github.com:Julesrobotics/demo-git-pineau.git'
etape14
* e9840e0 ajout idees par B
* d8cb89d modif readme par a
| * bebe69d correction readme par a
|/  
* 3a9d94c fin tp05
* 81030fe Update README.md
* 1127ecb Update README.md
* f800734 Ajout du README
* 8eef4c8 Final TP4
*   969373e resolution confliti
|\  
| * 71d73b3 modif feature c
* | 1a11d62 modif 1er ligne main
|/  
*   1f29dc4 Merge branch 'feature-b'
|\  
| * 22fd8e9 Ajout d'une ligne sur feature-b
* | 76f1355 ajout d'un autre fichier sur le main
|/  
* 9fe7e34 Ajout d'une ligne sur feature-a
* 1e69eca Premier commit
apres fetch, git va changer de branche et suprrimer tout le travail de B
etape 15
j'ai modifié le message du readme ce qui a provoquer un conflit
j'ai modifié le message pour qu'il n'y ai plus de conflit
les deux dev on modifier## Etape 18 - Tracabilite
URL du commit :
https://github.com/Julesrobotics/demo-git-pineau/commit/8f422b60c82cea0c3741023db3670d9a47646092
URL de l'issue :
https://github.com/Julesrobotics/demo-git-pineau/issues/1
L'issue a ete fermee automatiquement grace au mot-cle Closes #1 dans le message du commit.
