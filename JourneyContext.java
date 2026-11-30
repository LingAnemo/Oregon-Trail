import edu.soe104.oregon.api.*;
public class JourneyContext {
    private int lastDefendTurn=-1;
    private int huntToday=0;
    private int huntTurn=-1;

    //判断本回合有无其他人defend并领取defend职责//
    private boolean claimDefend(int turn){
        if(lastDefendTurn==turn) {
            return false;
        }
        lastDefendTurn = turn;
        return true;
    }

    public int claimHunt(int turn){
        if(huntTurn!=turn){
            huntTurn=turn;
            huntToday=0;
        }
        huntToday++;
        return huntToday;
    }

    public int getHuntToday(int turn){
        if(huntTurn!=turn){
            return 0;
        }
        return huntToday;
    }




    public boolean shouldDefend(Situation situation){
        return situation.isThreatened()&&claimDefend(situation.getTurn());
    }

    //共享食物，弹药，储存空间，存活人数，牛,现金的公共资源
    private int food;
    private int ammo;
    private int spaceParts;
    private int livingMembers;
    private int oxen;
    private int money;
    private int bareFood;
    private int meagerFood;

    public void updateForm (PartyState state){
        if(state==null){
            return;
        }
        food = state.getResources().amountOf(ResourceType.FOOD);
        ammo = state.getResources().amountOf(ResourceType.AMMO);
        spaceParts = state.getResources().amountOf(ResourceType.SPARE_PARTS);
        livingMembers = state.aliveMembers();
        oxen = state.getResources().amountOf(ResourceType.OXEN);
        bareFood=livingMembers+oxen;
        meagerFood=3*livingMembers+oxen;
    }

    public int getFood(){return food;}
    public int getAmmo(){return ammo;}
    public int getSpaceParts(){return spaceParts;}
    public int getLivingMembers(){return livingMembers;}
    public int getOxen(){return oxen;}
    public int getBareFood(){return bareFood;}
    public int getMeagerFood(){return meagerFood;}

    //双猎约束//
    public static int maxHunt(int food,int meagerFood,int bareFood){
        if(food<bareFood+5){
            return 2;
        }
        if (food<8*meagerFood){
            return 1;
        }
        return 0;
    }
}


