import edu.soe104.oregon.api.*;

public class TeamHunter extends Hunter{
    private final JourneyContext context;
    private static final int lowFood = 400;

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

        if(situation.getFoodLevel()<lowFood && situation.getAmmoLevel()>0){
            return Action.of(Action.Type.HUNT);
        }

        return Action.of(Action.Type.SCOUT);


    }
}
