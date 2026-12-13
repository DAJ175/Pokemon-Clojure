package poke.org;

public class PokemonGame {

    public void handleAction(String action) throws UnknownCommandException {
        switch (action) {
            case "exit":
                System.exit(0);
                break;
            case "start":
                System.out.println("Starting Pokemon Game");
                break;
            case "attack":
                System.out.println("Attacking Pokemon Game");
            break;
            default:
                throw new UnknownCommandException("Unknown command");
        }
    }
}
