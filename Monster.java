public class Monster
{
    private String name;
    private int attack;
    private int lp;
    private int xp;
    
    public Monster(String pName,int pAttack,int pLp)
    {
        name = pName;
        attack = pAttack;
        lp = pLp;
        xp = 3;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String pName)
    {
        name = pName;
    }
    public int getAttack()
    {
        return attack;
    }
    public void setAttack(int pAttack)
    {
        attack = pAttack;
    }
    public int getLp()
    {
        return lp;
    }
    public void setLp(int pLp)
    {
        lp = pLp;
    }
    public int getXp()
    {
        return xp;
    }
    public void setXp(int pXp)
    {
        xp = pXp;
    }                                                                                         
}
