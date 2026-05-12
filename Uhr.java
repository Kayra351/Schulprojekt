/**
 * Beschreiben Sie hier die Klasse Uhr.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Uhr
{
    int stunde;
    int minute;
    boolean istKaputt;

    public Uhr(int s, int m)
    { 
        stunde = s;
        minute = m;
        istKaputt = true;
    } 
    
    public void zeigeZeit()
    { 
        System.out.println("Die Uhr zeigt: "+ stunde + ":" + minute);
    } 
    
    public String getCode() 
    { 
        return "" + stunde + minute;
    } 
    
    public void zeigeHinweis() 
    { 
        System.out.println("Vieleicht hat die Zeit eine Bedeutung...");
    } 
} 
     