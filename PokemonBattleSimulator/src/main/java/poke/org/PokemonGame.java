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

        charmander.addMove(new Move("Ember", 40, "fire"));
        charmander.addMove(new Move("Tackle", 40, "normal"));
        charmander.addMove(new Move("Pound", 30, "normal"));
        charmander.addMove(new Move("Metal Claw", 50, "Steel"));
        battleState.addPlayerPokemon(charmander);
        squirtle.addMove(new Move("Bubble", 40, "water"));
        squirtle.addMove(new Move("Tackle", 40, "normal"));
        squirtle.addMove(new Move("Rapid spin", 50, "normal"));
        squirtle.addMove(new Move("Bite", 60, "dark"));
        battleState.addEnemyPokemon(squirtle);
    }
}
