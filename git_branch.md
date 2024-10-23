Pour créer votre branch, exécutez la commande suivante :

```bash
git branch <nom-de-votre-branch>
```
Utilisez un nom de branch qui décrit ce que vous faites précédé du type de branch (feature, fix, etc.).
Exemple : feature/collisions

Au moment de faire le premier push de votre branch, utilisez la commande suivante :

```bash
git push --set-upstream origin <nom-de-votre-branch>
```


Une fois que vous voulez merge votre branch avec la branche main exécutez les commandes suivantes :

```bash
git checkout main
git pull origin main
git checkout <nom-de-votre-branch>
git merge main
```

Une fois que vous avez vérifié que tout fonctionne, vous pouvez push votre branch sur le repo avec la commande suivante :

```bash
git push origin <nom-de-votre-branch>
```

Ensuite, vous pouvez créer une pull request sur GitHub pour demander à ce que votre branch soit mergée avec la branche main.