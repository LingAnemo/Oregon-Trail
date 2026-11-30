import edu.soe104.oregon.api.*;

public class TeamHunter extends Hunter{
    private final JourneyContext context;


    //constructor//
    public TeamHunter(String name,JourneyContext context){
        super(name);
        this.context = context;
    }

    @Override
    public Action act(Situation situation){
        if(context.shouldDefend(situation)){
            return Action.of(Action.Type.DEFEND);
        }
        int food = context.getFood();
        int livingMembers = context.getLivingMembers();
        int oxen = context.getOxen();
        int bareFood = context.getBareFood();
        int meagerFood = context.getMeagerFood();
        int maxHunt=context.maxHunt(food,bareFood,meagerFood);
        int huntBefore=context.getHuntToday(situation.getTurn());

        if(huntBefore<maxHunt&&situation.getAmmoLevel()>=2&&food<400){
            return Action.of(Action.Type.HUNT);
        }


        if(getHealth()<50){
            return Action.of(Action.Type.REST);
        }

        return Action.of(Action.Type.SCOUT);


    }
}
