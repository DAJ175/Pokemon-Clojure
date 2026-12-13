package poke.org;

public class Pokemon {
    public String name;
    public String type;
    public int hp;
    public int attack;
    public int specialAttack;
    public int defense;
    public int specialDefence;
    public int speed;
    public Move[] moves = new Move[4];

    public Pokemon (String name, String type, int hp,  int attack, int specialAttack, int defense, int specialDefence, int speed) {
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.attack = attack;
        this.specialAttack = specialAttack;
        this.defense = defense;
        this.specialDefence = specialDefence;
        this.speed = speed;
    }

    public void addMove(Move m){
        for(int i = 0; i < moves.length; i++){
            if(moves[i] == null){
                moves[i] = m;
                break;
            }
            if(i == moves.length-1){
                System.out.println("There is no more space for this move");
            }
        }
    }
}
