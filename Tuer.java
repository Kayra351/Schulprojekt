import java.util.*;

/**
 * Tuer verbindet zwei Orte und kann verschlossen sein.
 * Schlüssel werden (wie das restliche Inventar) als Strings geführt;
 * "Generalschlüssel" passt immer, ein passender Farbname passt bei Farbtüren.
 */
public class Tuer {
    private Ort von;
    private Ort nach;
    private boolean istGesperrt;
    private String benoetigterSchluessel;
    private String farbe;          // null = keine Farbtür
    private Türfalle türfalle;     // null = keine Falle

    public Tuer(Ort von, Ort nach, boolean istGesperrt, String benoetigterSchluessel, boolean hatTürfalle) {
        this.von = von;
        this.nach = nach;
        this.istGesperrt = istGesperrt;
        this.benoetigterSchluessel = benoetigterSchluessel;
        this.türfalle = hatTürfalle ? new Türfalle() : null;
        this.farbe = null;
    }

    public Tuer(Ort von, Ort nach, boolean istGesperrt, String benoetigterSchluessel, boolean hatTürfalle, String farbe) {
        this(von, nach, istGesperrt, benoetigterSchluessel, hatTürfalle);
        this.farbe = farbe;
    }

    public boolean istGesperrt()      { return istGesperrt; }
    public String getFarbe()          { return farbe; }
    public boolean hatTürfalle()      { return türfalle != null; }
    public String getBenoetigterSchluessel() { return benoetigterSchluessel; }

    public boolean verbindet(Ort a, Ort b) {
        return (von == a && nach == b) || (von == b && nach == a);
    }

    public static Tuer findeZwischen(Ort a, Ort b, List<Tuer> tueren) {
        for (Tuer t : tueren) {
            if (t.verbindet(a, b)) return t;
        }
        return null;
    }

    public boolean oeffnen(List<String> inventar, MC mc) {
        if (!istGesperrt) return true;

        for (String item : new ArrayList<>(inventar)) {
            boolean passt = item.equalsIgnoreCase(benoetigterSchluessel)
                         || item.equalsIgnoreCase("Generalschlüssel");
            if (!passt && farbe != null && item.toLowerCase().contains(farbe.toLowerCase())) {
                passt = true;
            }
            if (passt) {
                istGesperrt = false;
                inventar.remove(item);
                System.out.println("Du hast die Tür mit '" + item + "' geöffnet.");
                if (türfalle != null) {
                    türfalle.öffneTür(mc);
                }
                return true;
            }
        }
        System.out.println("Diese Tür ist gesperrt! Du brauchst: " + benoetigterSchluessel);
        return false;
    }
}
