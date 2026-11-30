import edu.soe104.oregon.api.*;
public class MyStrategy implements PartyStrategy{

    private static final int lowRunway = 0;
    private static final int highRunway = 0;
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

        int food = state.getResources().amountOf(ResourceType.FOOD);
        int livingMembers = state.aliveMembers();
        int oxen = state.getResources().amountOf(ResourceType.OXEN);
        int foodPerTurn = 2*livingMembers+2*oxen;
        int runway = foodPerTurn==0?99 : food/foodPerTurn;
        Directive.Ration ration;//声明速度变量

//预先计算食物是否能支撑未来行程以改变配速//
        if(runway<lowRunway){
            ration=Directive.Ration.BARE;
        }
        else if(runway>highRunway){
            ration=Directive.Ration.FULL;
        }
        else{
            ration=Directive.Ration.MEAGER;
        }
        return new Directive(Directive.Pace.NORMAL,ration);
    }



}
