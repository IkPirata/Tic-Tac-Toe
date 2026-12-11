public class Player {
    private String name;
    private String symbol;
    private boolean ai;

    public Player(String name, String symbol, boolean ai){
        this.name = name;
        this.symbol = symbol;
        this.ai = ai;
    }
    public String getSymbol(){
        return symbol;
    }

    public String getName() {
        return name;
    }

    public boolean isAi() {
        return ai;
    }
}
