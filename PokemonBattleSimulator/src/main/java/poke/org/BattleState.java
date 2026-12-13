package poke.org;

import java.util.ArrayList;

public class BattleState {
    private ArrayList<Pokemon> playerPokemons = new ArrayList<>();
    private ArrayList<Pokemon> enemyPokemons = new ArrayList<>();

    public void addPlayerPokemon(Pokemon p) {
        playerPokemons.add(p);
    }

    public void addEnemyPokemon(Pokemon p) {
        enemyPokemons.add(p);
    }

    public ArrayList<Pokemon> getPlayerPokemons() {
        return playerPokemons;
    }

    public ArrayList<Pokemon> getEnemyPokemons() {
        return enemyPokemons;
    }
}
