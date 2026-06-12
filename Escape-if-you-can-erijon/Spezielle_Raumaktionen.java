/**
 * Spezielle_Raumaktionen - Weist einem Ort zufällig ein Event zu.
 * Mögliche Events: shop, monster, gegner, fallen, raetsel
 *
 * @author ()
 * @version (27.03.2026)
 */
public class Spezielle_Raumaktionen
{
    // Weist dem Raum ein zufälliges Special-Event zu
    public static void zufaelligesEvent(Ort raum)
    {
        int zufallszahl = (int)(Math.random() * 6) + 1;
        switch (zufallszahl) {
            case 1:
                raum.setSpecial("shop");
                System.out.println("In diesem Raum gibt es einen Shop.");
                break;
            case 2:
                raum.setSpecial("raetsel");
                System.out.println("Ein Rätsel wartet in diesem Raum.");
                break;
            case 3:
                raum.setSpecial("monster");
                System.out.println("Ein Monster lauert in diesem Raum!");
                break;
            case 4:
                raum.setSpecial("gegner");
                System.out.println("Ein Gegner versteckt sich in diesem Raum!");
                break;
            case 5:
                raum.setSpecial("fallen");
                System.out.println("Eine Falle ist in diesem Raum versteckt.");
                break;
            default:
                raum.setSpecial("");
                System.out.println("Dieser Raum ist ruhig.");
                break;
        }
    }

    // Setzt ein bestimmtes Event manuell
    public static void setzeEvent(Ort raum, String event)
    {
        raum.setSpecial(event);
    }
}
