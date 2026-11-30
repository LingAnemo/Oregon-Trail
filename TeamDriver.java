import edu.soe104.oregon.api.*;

public class TeamDriver extends Driver {

    private final JourneyContext context;

//Constructor//
    public TeamDriver(String name,JourneyContext context){
        super(name);
        this.context = context;
    }

    @Override
    public Action act(Situation situation){

            return Action.of(Action.Type.SCOUT);
        }

    }
