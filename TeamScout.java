import edu.soe104.oregon.api.*;

public class TeamScout extends Scout{

    private final JourneyContext context;

    //constructor//
    public TeamScout(String name,JourneyContext context){
        super(name);
        this.context = context;

    }
    @Override
    public Action act(Situation situation){

            return Action.of(Action.Type.SCOUT);
        }

    }
