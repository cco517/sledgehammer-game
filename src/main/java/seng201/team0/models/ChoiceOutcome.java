package seng201.team0.models;

public class ChoiceOutcome {
    private final String message;
    private final int chance;
    private final String stat;
    private final int change;

    public ChoiceOutcome(String message, int chance, int change){
        this.message = message;
        this.chance = chance;
        this.stat = "gold";
        this.change = change;
    }

    public ChoiceOutcome(String message, int chance, String stat, int change){
        this.message = message;
        this.chance = chance;
        this.stat = stat;
        this.change = change;
    }

    public String getMessage(){ return message;}

    public int getChance(){ return chance;}

    public String getStat(){ return stat;}

    public int getChange(){ return change;}


}
