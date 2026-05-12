
/**
 * Beschreiben Sie hier die Klasse Messer.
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

    public void angreifen() 
    { 
        if(haltbarkeit > 0) 
        { 
            haltbarkeit--;
            System.out.println(name + "Greift an und macht" + "Schaden!");
        } 
        else
        { 
            System.out.println(name + "Ist kaputt!");
        } 
} 

public void schaerfen() 
{ 
    schaerfe = 10;
    System.out.println(name + "Wurde geschärft.");
} 

public boolean istKaputt()
{ 
    return haltbarkeit <= 0;
} 

public void zeigeInfo()
{ 
    System.out.println("Messer: " + name);
    System.out.println("Schaden: " + schaden);
    System.out.println("Schärfe: " + schaerfe);
    System.out.println("Haltbarkeit: " + haltbarkeit);
} 
} 
