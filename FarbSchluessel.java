
/**
 * Beschreiben Sie hier die Klasse FarbSchluessel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class FarbSchluessel implements Schluessel
{
    String name;
    String farbe;
    int haltbarkeit;
    boolean istAktiv;

    public FarbSchluessel(String n, String f, int h)
    {
        name = n;
        farbe = f;
        haltbarkeit = h;
        istAktiv = true;

    }

    public String getName()
    {
        return name;
    }

    public String getFarbe()
    {
        return farbe;
    }

    public boolean passtZuFarbe(String tuerFarbe)
    {
        return farbe.equalsIgnoreCase(tuerFarbe);
    }

    public void benutzen()
    { 
        if (haltbarkeit > 0) 
        { 
            haltbarkeit--;
            System.out.println("Schlüssel ist kaputt."); 
        } 
    } 
    public boolean istBenutzbar() 
    { 
        return istAktiv;
    } 
    
    public void zeigeInfo() 
    { 
        System.out.println("Farbschlüssel: " + name); 
        System.out.println(" Haltbarkeit: " + haltbarkeit); 
    } 
}
