import edu.soe104.oregon.api.*;
public class MyStrategy implements PartyStrategy{

    private final JourneyContext context;

    public MyStrategy(JourneyContext context){
        this.context=context;
    }



    @Override
    public Directive decide(PartyState state){
        context.updateForm(state);//读取共享上下文内的队伍状态数据//
        //防御输入state为空//
        if (state == null){
            return new Directive(Directive.Pace.NORMAL, Directive.Ration.MEAGER);
        }

        int food = context.getFood();
        int livingMembers = context.getLivingMembers();
        int oxen = context.getOxen();
        int bareFood = context.getBareFood();
        int meagerFood = context.getMeagerFood();
        Directive.Ration ration;//声明速度变量

//预先计算食物是否能支撑未来行程以改变配速//
        if(food>=meagerFood){
            ration=Directive.Ration.MEAGER;
        }
        else{
            ration=Directive.Ration.BARE;
        }
        return new Directive(Directive.Pace.NORMAL,ration);
    }



}
