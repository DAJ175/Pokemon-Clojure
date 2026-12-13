package poke.org;

import java.util.Scanner;

public class Terminal implements Runnable{
    private Scanner sc = new Scanner(System.in);
    private PokemonGame game = new PokemonGame();

    @Override
    public void run() {
        while(sc.hasNextLine()){
            String input = sc.nextLine();
            try {
                game.handleAction(input);
            }  catch (UnknownCommandException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
