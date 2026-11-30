import edu.soe104.oregon.api.*;

public class TeamMechanic extends Mechanic {
    private final JourneyContext context;

    //constructor//
    public TeamMechanic(String name,JourneyContext context){
        super(name);
        this.context = context;

    }
    @Override
    public Action act(Situation situation){
            return Action.of(Action.Type.SCOUT);
        }

    }
