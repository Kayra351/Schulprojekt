/**
 * Messer - Nahkampfwaffe des Spielers
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Messer
{
    String name;
    int schaden;
    int schaerfe;
    int haltbarkeit;

    public Messer(String n, int s, int sch, int h)
    {
        name = n;
        schaden = s;
        schaerfe = sch;
        haltbarkeit = h;
    }

    // Greift ein Monster an und gibt den gemachten Schaden zurück
    public int angreifen(Monster monster)
    {
        if (istKaputt())
        {
            System.out.println(name + " ist kaputt und kann nicht angreifen!");
            return 0;
        }
        haltbarkeit--;
        int gesamtSchaden = schaden + (schaerfe / 2);
        monster.setLp(monster.getLp() - gesamtSchaden);
        System.out.println("Du greifst " + monster.getName() + " mit " + name + " an und machst " + gesamtSchaden + " Schaden!");
        System.out.println(monster.getName() + " hat noch " + monster.getLp() + " LP.");
        return gesamtSchaden;
    }

    // Greift den MC an (Monster benutzt das Messer gegen den Spieler)
    public int angreifen(MC mc)
    {
        if (istKaputt())
        {
            System.out.println(name + " ist kaputt!");
            return 0;
        }
        haltbarkeit--;
        int gesamtSchaden = schaden + (schaerfe / 2);
        mc.setLp(mc.getLp() - gesamtSchaden);
        System.out.println(name + " trifft dich für " + gesamtSchaden + " Schaden! Du hast noch " + mc.getLp() + " LP.");
        return gesamtSchaden;
    }

    public void schaerfen()
    {
        schaerfe = 10;
        System.out.println(name + " wurde geschärft.");
    }

    public boolean istKaputt()
    {
        return haltbarkeit <= 0;
    }

    public String getName()     { return name; }
    public int getSchaden()     { return schaden; }
    public int getSchaerfe()    { return schaerfe; }
    public int getHaltbarkeit() { return haltbarkeit; }

    public void zeigeInfo()
    {
        System.out.println("Messer:      " + name);
        System.out.println("Schaden:     " + schaden);
        System.out.println("Schärfe:     " + schaerfe);
        System.out.println("Haltbarkeit: " + haltbarkeit);
    }
}
