import edu.soe104.oregon.api.*;

public class TeamDoctor extends Doctor {
    private final JourneyContext context;

    //constructor//
    public TeamDoctor(String name, JourneyContext context) {
        super(name);
        this.context = context;
    }

    @Override
    public Action act(Situation situation) {
        int food = context.getFood();
        int livingMembers = context.getLivingMembers();
        int oxen = context.getOxen();
        int bareFood = context.getBareFood();
        int meagerFood = context.getMeagerFood();
        int maxHunt=context.maxHunt(food,bareFood,meagerFood);
        int huntBefore=context.getHuntToday(situation.getTurn());

        if (context.shouldDefend(situation)) {
            return Action.of(Action.Type.DEFEND);
        }

        if(getHealth()<50){
            return Action.of(Action.Type.REST);
        }

        if (situation.getPartyHealthAverage() < 70&&food>=meagerFood) {
            return Action.of(Action.Type.HEAL);
        }

        if(huntBefore<maxHunt&&food<bareFood&&situation.getAmmoLevel()>=2){
            return Action.of(Action.Type.HUNT);
        }

        return Action.of(Action.Type.SCOUT);

    }
}
