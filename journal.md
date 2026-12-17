# TP07
## 1 — Le projet sur GitHub (10 min)
## 2 — Le workflow minimal (15 min)
### Etape 5
| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   |     17:48  |   10 secondes    | —           |
| 1er run |   18:10    |    18 secondes  |      https://github.com/ian8100/demo-cicd-redor/actions/runs/49598650994/attempts/1       |
| 2e run  |    18:20   |    20 secondes   |     https://github.com/ian8100/demo-cicd-redor/actions/runs/49598650994/     |

#### Run 1
Le cache Maven n'a pas été trouvé :

` ligne 33 : maven cache is not found `

Diagnostique : Du temps a été pris pour créer le cache

#### Run 2
Le cache maven éxiste et a été restauré :

ligne 1102 : `Cache restored successfully`

ligne 1103 : `Cache restored from key: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f`

Diagnostique : Le cache éxiste déjà, la restauration prend moins de temps que la création.


## 3 — La matrice (15 min)
### Etape 7
Bon j'ai oublié de de faire ma prédiction avant de push mais selon moi en passant **maven.compiler.release** à **25** alors le job appelant la version **21** échoue.

#### maven.compiler.release -> 25

Job en version 21:

```bash
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]
```

Job en version 25:

`RAS`

#### maven.compiler.release -> 21
Job en version 21:

`RAS`

Job en version 25:

`RAS`
## 4 — L'artifact (15 min)
### Etape 9
```bash
❯ curl --request GET "localhost:8080/version"

{"version":"0.1.0-SNAPSHOT"}⏎   
```
 ### Etape 10

 Prédiction: Je pense que le job sera rouge car "actions/upload-artifact@v7" va echouer (à cause du mauvais path). La doc de "upload-artifact" indique la possibilité d'utiliser "if-no-files-found" avec une option "ignore". Je suppose donc que sans cette otpion la tâche va retrouner une erreur passant ainsi le job en rouge.

 # TP08

## 1 — Lire les tests existants (10 min)
### Etape 1

``` java
  @Test
  @DisplayName("parse reads MAJOR.MINOR.PATCH")
  void parse_reads_the_three_numbers() {
    Version version = Version.parse("1.4.2");   // Executé

    assertEquals(1, version.major());      // Vérifié
    assertEquals(4, version.minor());      // Vérifié
    assertEquals(2, version.patch());      // Vérifié
  }

  @Test
  @DisplayName("a feature resets the patch")
  void next_minor_resets_the_patch() {
    Version next = Version.parse("1.4.2").nextMinor();  // Executé

    assertEquals("1.5.0", next.toString());             // Vérifié
  }

  @Test
  @DisplayName("versions compare number by number, not as text")
  void compare_is_numeric() {
    assertTrue(Version.parse("1.10.0").compareTo(Version.parse("1.9.0")) > 0); // Exécuté ET Vérifié
  }

  @Test
  @DisplayName("a malformed version is rejected, never guessed")
  void parse_rejects_garbage() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.4"));   // Executé ET Vérifié
  }
```
## 3 — Le seuil de couverture (20 min)
### Etape 7
Prédiction : Je pense que la quantité de méthode couvertes par les tests est d'au moins 80% (on couvre 5/6 méthodes). Donc selon moi le build passera.\
Quelle méthode de Version aucun test n'appelle-t-elle ? -> nextPatch()

## 4 — L'analyse statique, bloquante (30 min)
### Etape 12
```bash
[ERROR] Failed to execute goal org.jacoco:jacoco-maven-plugin:0.8.15:check (check) on project demo-cicd: Coverage checks have not been met. See log for details. -> [Help 1]
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
```
Lien vers le run : https://github.com/ian8100/demo-cicd-redor/actions/runs/50101584407/job/154474371034?pr=1


Interprétation : La règle reproche au code de ne pas avoir valider la condition vérifier par "check"