/**
 * Wurfmesser - Fernkampfwaffe des Spielers
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Wurfmesser
{
    String name;
    int schaden;
    int anzahl;
    int trefferchance; // in Prozent (0-100)

    public Wurfmesser(String n, int s, int a, int t)
    {
        name          = n;
        schaden       = s;
        anzahl        = a;
        trefferchance = t;
    }

    // Wirft auf ein Monster - gibt gemachten Schaden zurück (0 = Verfehlt)
    public int werfen(Monster monster)
    {
        if (istLeer())
        {
            System.out.println("Keine Wurfmesser mehr!");
            return 0;
        }
        anzahl--;
        if (treffer())
        {
            monster.setLp(monster.getLp() - schaden);
            System.out.println("Treffer! Du machst " + schaden + " Schaden an " + monster.getName() + "! " + monster.getName() + " hat noch " + monster.getLp() + " LP.");
            return schaden;
        }
        else
        {
            System.out.println("Verfehlt! Das Wurfmesser geht daneben.");
            return 0;
        }
    }

    // Wirft ohne Ziel (alte Version)
    public void werfen()
    {
        if (istLeer())
        {
            System.out.println("Keine Wurfmesser mehr!");
            return;
        }
        anzahl--;
        if (treffer())
            System.out.println("Treffer! Schaden: " + schaden);
        else
            System.out.println("Verfehlt!");
    }

    public boolean treffer()
    {
        int zufallszahl = (int)(Math.random() * 100);
        return zufallszahl < trefferchance;
    }

    public boolean istLeer()
    {
        return anzahl <= 0;
    }

    public void nachladen(int n)
    {
        anzahl += n;
        System.out.println(n + " Wurfmesser aufgeladen. Gesamt: " + anzahl);
    }

    public String getName()         { return name; }
    public int    getSchaden()      { return schaden; }
    public int    getAnzahl()       { return anzahl; }
    public int    getTrefferchance(){ return trefferchance; }

    public void zeigeInfo()
    {
        System.out.println("Wurfmesser:    " + name);
        System.out.println("Schaden:       " + schaden);
        System.out.println("Anzahl:        " + anzahl);
        System.out.println("Trefferchance: " + trefferchance + "%");
    }
}
