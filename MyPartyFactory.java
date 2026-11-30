import edu.soe104.oregon.api.*;
import java.util.List;

public class MyPartyFactory implements PartyFactory{

    private final JourneyContext context = new JourneyContext();//共享上下文入口//

    //创建角色//
    @Override
    public List<Member>createMembers(){
        return List.of(
                new TeamDoctor("ren",context),
                new TeamHunter("qzz",context),
                new TeamHunter("bxc",context)


                        );
    }

    @Override
    public List<Purchase> buySupplies(){
        return List.of(new Purchase(ResourceType.OXEN,4),
                new Purchase(ResourceType.FOOD,480),
                new Purchase(ResourceType.AMMO,270),
                new Purchase(ResourceType.SPARE_PARTS,2)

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
