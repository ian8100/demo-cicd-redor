## 1 — Le projet sur GitHub (10 min)
## 2 — Le workflow minimal (15 min)
### Etape 5
| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   |     17:48  |   10 secondes    | —           |
| 1er run |   18:10    |    18 secondes  |             |
| 2e run  |    18:20   |    20 secondes   |             |

Lors du premier run le cache Maven n'a pas été trouvé :

` ##[debug]No file matched [**/.mvn/wrapper/maven-wrapper.properties] for the maven-wrapper cache, skipping. `

> **Note :** le téléchargement aurait du rallonger le premier run par rapport aux deuxième selon moi (à cause du téléchargement du cache). Après vérification le setup-java contenant la ligne ci-dessus est bien le premier (18 secondes)


## 3 — La matrice (15 min)
### Etape 7
Bon j'ai oublié de de faire ma prédiction avant de push mais selon moi en passant **maven.compiler.release** à **25** alors le job appelant la version **21** échoue.

Erreur :
`[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]`
