
/**
 * Beschreiben Sie hier die Klasse GeneralSchluessel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class GeneralSchluessel implements Schluessel
{
    String name;
    int haltbarkeit;
    boolean istAktiv;
    
    public GeneralSchluessel(String n, int h)
    {
        name = n;
        haltbarkeit = h;
        istAktiv = true;
        
    }
    
    public void benutzen()
    { 
        if(istAktiv && haltbarkeit > 0)
        { 
            haltbarkeit--;
            System.out.println("Tür geöffnet mit Generalschlüssel.");
        } 
        else 
        { 
            System.out.println("Schlüssel kann nicht benutzt werden.");
        } 
        if(haltbarkeit == 0) 
        { 
            istAktiv = false;
            System.out.println("Schlüssel ist kaputt.");
        } 

    } 
    
    public boolean istBenutzbar()
    {
        return istAktiv;
    }

    public String getName()
    {
        return name;
    }

    public void zeigeInfo()
    {
        System.out.println("Generalschlüssel:" + name);
        System.out.println("Haltbarkeit:" + haltbarkeit);
    } 
}
