| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   |     17:48  |   10 secondes    | —           |
| 1er run |   18:10    |    18 secondes  |             |
| 2e run  |    18:20   |    20 secondes   |             |

Lors du premier run le cache Maven n'a pas été trouvé :
' ##[debug]No file matched [**/.mvn/wrapper/maven-wrapper.properties] for the maven-wrapper cache, skipping. '
(le téléchargement aurait du rallonger le premier run par rapport aux deuxième. Après vérification le setup-java contenant la ligne ci dessus est bien le premier)
