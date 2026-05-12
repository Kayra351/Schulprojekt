
/**
 * Beschreiben Sie hier die Klasse Gemälde.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Gemälde
{
    String titel;
    String datum;
    
    public void Gemaelde(String t, String d)
    { 
        titel = t;
        datum = d;
    } 
    
    public void ansehen() 
    { 
        System.out.println("Gemälde: " + titel);
        System.out.println("Gemalt am: " + datum);
    } 
    
    public void zeigeHinweis() 
    { 
        System.out.println("Vieleicht hat das Datum eine Bedeutung...");
    } 
} 