import edu.soe104.oregon.api.*;
import java.util.List;

public class MyPartyFactory implements PartyFactory{

    private final JourneyContext context = new JourneyContext();//共享上下文入口//

    //创建角色//
    @Override
    public List<Member>createMembers(){
        return List.of(
                new TeamHunter("qzz",context),
                new TeamHunter("bxc",context),
                new TeamDoctor("suk",context),
                new TeamScout("ren",context),
                new TeamDriver("cdd",context)
                        );
    }

    //总体行进策略//
    @Override
    public PartyStrategy strategy(){
        return new MyStrategy(context);
    }

    //resolver//
    @Override
    public Resolver resolver(){
        return new MyResolver(context);
    }

}
