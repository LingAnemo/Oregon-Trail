import edu.soe104.oregon.api.*;

public class TeamDoctor extends Doctor {
    private final JourneyContext context;
    private static final int lowHealth = 50;

    //constructor//
    public TeamDoctor(String name, JourneyContext context) {
        super(name);
        this.context = context;
    }

    @Override
    public Action act(Situation situation) {

        if (context.shouldDefend(situation)) {
            return Action.of(Action.Type.DEFEND);

        }
        if (situation.getPartyHealthAverage() < lowHealth) {
            return Action.of(Action.Type.HEAL);
        }

        return Action.of(Action.Type.SCOUT);

    }
}
