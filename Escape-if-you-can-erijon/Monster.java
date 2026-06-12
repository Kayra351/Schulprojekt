/**
 * Monster - Gegner im Kampf
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Monster
{
    private String name;
    private int attack;
    private int lp;
    private int xp;

    public Monster(String pName, int pAttack, int pLp)
    {
        name   = pName;
        attack = pAttack;
        lp     = pLp;
        xp     = 3;
    }

    // Monster greift den MC an und gibt den Schaden zurück
    public int angreifen(MC mc)
    {
        if (lp <= 0)
        {
            System.out.println(name + " ist bereits besiegt!");
            return 0;
        }
        mc.setLp(mc.getLp() - attack);
        System.out.println(name + " greift dich an und macht " + attack + " Schaden! Du hast noch " + mc.getLp() + " LP.");
        return attack;
    }

    public boolean istBesiegt()
    {
        return lp <= 0;
    }

    // --- GETTER & SETTER ---
    public String getName()          { return name; }
    public void   setName(String pName)  { name = pName; }
    public int    getAttack()        { return attack; }
    public void   setAttack(int pAttack) { attack = pAttack; }
    public int    getLp()            { return lp; }
    public void   setLp(int pLp)    { lp = pLp; }
    public int    getXp()            { return xp; }
    public void   setXp(int pXp)    { xp = pXp; }
}
