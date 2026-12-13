(ns poke.org.core)

(defn chooseEnemyMove [battleState]
  (let [playerPokemons (.getPlayerPokemons battleState)
        enemyPokemons (.getEnemyPokemons battleState)]
    (doseq [pokemon playerPokemons]
      (println (.name pokemon )))
    (doseq [pokemon enemyPokemons]
      (println (.name pokemon)))
    )
  )