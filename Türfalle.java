/**
 * Beschreiben Sie hier die Klasse Türfalle.
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */

import java.util.Random;

public class Türfalle
{
    private int fallentür;
    private Random zufall;

    public Türfalle()
    {
        zufall = new Random();
        fallentür = zufall.nextInt(3) + 1;
    }

    public int getFallentür()
    {
        return fallentür;
    }

    public void öffneTür(MC mc)
    {
        switch (fallentür)
        {
            case 1:
                System.out.println("Die Tür geht hinter dir zu");
                break;
            case 2:
                System.out.println("Ein Monster erscheint aus der Dunkelheit und verfolgt den Spieler");
                break;
            case 3:
                System.out.println("Eine Falltür öffnet sich unter dem Spieler und er fällt eine Etage hinunter");
                break;
            default:
                System.out.println("Nichts passiert.");
        }
    }
}
