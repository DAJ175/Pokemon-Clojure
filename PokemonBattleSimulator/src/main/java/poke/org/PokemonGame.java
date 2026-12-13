package poke.org;

import clojure.java.api.Clojure;
import clojure.lang.IFn;

public class PokemonGame {
    private BattleState battleState;

    public void handleAction(String action) throws UnknownCommandException {
        switch (action) {
            case "exit":
                System.exit(0);
                break;
            case "start":
                startGame();
                System.out.println("Starting Pokemon Game");
                break;
            case "attack":
                proceedBattle(new Move("Tackle", 20, "normal"));
                System.out.println("Attacking Pokemon Game");
            break;
            default:
                throw new UnknownCommandException("Unknown command");
        }
    }

    private void proceedBattle(Move move) {
        // load namespace
        IFn require = Clojure.var("clojure.core", "require");
        require.invoke(Clojure.read("poke.org.core"));

        // find function
        IFn chooseEnemyMove = Clojure.var("poke.org.core", "chooseEnemyMove");
        chooseEnemyMove.invoke(battleState);
    }

    private void startGame() {
        battleState = new BattleState();
        // magic numbers needs to change
        Pokemon charmander = new Pokemon(
                "Charmander",
                "fire",
                40,
                20,
                25,
                20,
                15,
                30);

        Pokemon squirtle = new Pokemon("Squirtle",
                "water",
                40,
                10,
                25,
                30,
                35,
                20
        );
        Move ember = new Move("Ember", 20, "fire");
        charmander.addMove(ember);
        charmander.addMove(ember);
        charmander.addMove(ember);
        charmander.addMove(ember);
        battleState.addPlayerPokemon(charmander);
        Move bubble = new Move("Bubble", 20, "water");
        squirtle.addMove(bubble);
        squirtle.addMove(bubble);
        squirtle.addMove(bubble);
        squirtle.addMove(bubble);
        battleState.addEnemyPokemon(squirtle);
    }
}
