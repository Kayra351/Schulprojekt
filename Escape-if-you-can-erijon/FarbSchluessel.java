
/**
 * Beschreiben Sie hier die Klasse FarbSchluessel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class FarbSchluessel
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

    public boolean passtZu(Tuer t)
    {
        return farbe.equals(t);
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
