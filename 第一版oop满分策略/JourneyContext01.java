import edu.soe104.oregon.api.*;
public class JourneyContext {
    private int lastDefendTurn=-1;

    //判断本回合有无其他人defend并领取defend职责//
    private boolean claimDefend(int turn){
        if(lastDefendTurn==turn) {
            return false;
        }
        lastDefendTurn = turn;
        return true;
    }

    public boolean shouldDefend(Situation situation){
        return situation.isThreatened()&&claimDefend(situation.getTurn());
    }

    //共享食物，弹药，储存空间，存活人数，牛的公共资源
    private int food;
    private int ammo;
    private int spaceParts;
    private int livingMembers;
    private int oxen;

    public void updateForm (PartyState state){
        if(state==null){
            return;
        }
        food = state.getResources().amountOf(ResourceType.FOOD);
        ammo = state.getResources().amountOf(ResourceType.AMMO);
        spaceParts = state.getResources().amountOf(ResourceType.SPARE_PARTS);
        livingMembers = state.aliveMembers();
        oxen = state.getResources().amountOf(ResourceType.OXEN);
    }

    public int getFood(){return food;}
    public int getAmmo(){return ammo;}
    public int getSpaceParts(){return spaceParts;}
    public int getLivingMembers(){return livingMembers;}
    public int getOxen(){return oxen;}

}
