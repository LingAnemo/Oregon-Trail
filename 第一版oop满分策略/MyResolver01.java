import edu.soe104.oregon.api.*;
public class MyResolver implements Resolver {
    private final JourneyContext context;
    public MyResolver(JourneyContext context) {
        this.context = context;
    }
    @Override
    public Resolution resolve(Event event){
        if (event==null){
            return Resolution.of(Resolution.Choice.AVOID);
        }

        String kind=event.kind();
        if (kind==null){
            return Resolution.of(Resolution.Choice.AVOID);
        }
        if("RIVER".equals(kind)){
            return Resolution.of(Resolution.Choice.SAFE);
        }
        if("STORM".equals(kind)){
            return Resolution.of(Resolution.Choice.SAFE);
        }
        if("BREAKDOWN".equals(kind)){
            return Resolution.of(Resolution.Choice.SAFE);
        }
        if("ATTACK".equals(kind)){
            return Resolution.of(Resolution.Choice.SAFE);
        }
        if("HUNT_OPP".equals(kind)){
            if (context.getAmmo()>=2&&context.getAmmo()<480){
                return Resolution.of(Resolution.Choice.SAFE);
            }
            return Resolution.of(Resolution.Choice.AVOID);
        }
        if("ILLNESS".equals(kind)){
            if(context.getFood()>=3* context.getLivingMembers()+10 ){
                return Resolution.of(Resolution.Choice.SAFE);//考虑判定是否加10//
            }
            return Resolution.of(Resolution.Choice.AVOID);
        }
        if("THEFT".equals(kind)){
            if(context.getFood()>=15){
                //考虑判定条件//
                return Resolution.of(Resolution.Choice.SAFE);
            }return Resolution.of(Resolution.Choice.AVOID);
        }
        if("BAD_TRAIL".equals(kind)){
            return Resolution.of(Resolution.Choice.SAFE);
        }
        if("TRADER".equals(kind)){

        }
        return Resolution.of(Resolution.Choice.AVOID);
    }
}
