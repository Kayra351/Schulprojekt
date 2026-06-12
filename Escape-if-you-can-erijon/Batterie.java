
/**
 * Beschreiben Sie hier die Klasse Batterie.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Batterie
{
    int ladung;
    
    public Batterie(int l)
    {
        ladung = l;
    }

    public void verbrauchen()
    { 
        if(ladung > 0)
        { 
            ladung--;
        }
    } 
    public boolean istLeer()
    { 
        return ladung <= 0;
    } 
} 