import java.util.*;

/**
 * Tuer verbindet zwei Orte und kann durch einen Schluessel
 * (Code-, Rätsel-, Farb- oder Generalschlüssel) verschlossen sein.
 */
public class Tuer {
    private Ort von;
    private Ort nach;
    private boolean offen;
    private Schluessel schluessel;  // null = immer offen
    private String tuerFarbe;       // nur für FarbSchluessel relevant
    private Türfalle türfalle;      // null = keine Falle

    public Tuer(Ort von, Ort nach, Schluessel schluessel) {
        this.von = von;
        this.nach = nach;
        this.schluessel = schluessel;
        this.offen = (schluessel == null);
        this.tuerFarbe = null;
        this.türfalle = null;
    }

    public Tuer(Ort von, Ort nach, Schluessel schluessel, boolean hatTürfalle) {
        this(von, nach, schluessel);
        this.türfalle = hatTürfalle ? new Türfalle() : null;
    }

    // Für Farbtüren
    public Tuer(Ort von, Ort nach, FarbSchluessel schluessel, String tuerFarbe) {
        this(von, nach, (Schluessel) schluessel);
        this.tuerFarbe = tuerFarbe;
    }

    public boolean versucheOeffnen(List<String> inventar, Scanner scanner) {
        if (offen) return true;

        String schluesselName = schluessel.getName();
        boolean hatSchluessel = inventar.stream()
            .anyMatch(i -> i.equalsIgnoreCase(schluesselName));

        if (!hatSchluessel) {
            System.out.println("Tür verschlossen! Du brauchst: " + schluesselName);
            return false;
        }

        boolean geoeffnet = false;

        if (schluessel instanceof CodeSchluessel cs) {
            if (!cs.istBenutzbar()) {
                System.out.println("Gib den Code ein:");
                cs.codeEingeben(scanner.nextLine());
            }
            if (cs.istBenutzbar()) {
                oeffne(schluessel);
                geoeffnet = true;
            }
        }
        else if (schluessel instanceof ReatselSchluessel rs) {
            if (!rs.istBenutzbar()) {
                rs.loese(scanner);
            }
            if (rs.istBenutzbar()) {
                oeffne(schluessel);
                geoeffnet = true;
            }
        }
        else if (schluessel instanceof FarbSchluessel fs) {
            if (tuerFarbe != null && !fs.passtZuFarbe(tuerFarbe)) {
                System.out.println("Falscher Farbschlüssel für diese Tür!");
            } else {
                oeffne(schluessel);
                geoeffnet = true;
            }
        }
        else if (schluessel.istBenutzbar()) {
            oeffne(schluessel);
            geoeffnet = true;
        }

        if (geoeffnet) {
            inventar.removeIf(i -> i.equalsIgnoreCase(schluesselName));
            System.out.println(schluesselName + " wurde verbraucht.");
        }

        return geoeffnet;
    }

    void oeffne(Schluessel s) {
        s.benutzen();
        offen = true;
        System.out.println("Tür ist jetzt offen!");
        if (türfalle != null) {
            türfalle.öffneTür(null);
        }
    }

    public boolean verbindet(Ort a, Ort b) {
        return (von == a && nach == b) || (von == b && nach == a);
    }

    public static Tuer findeZwischen(Ort a, Ort b, List<Tuer> tueren) {
        for (Tuer t : tueren) {
            if (t.verbindet(a, b)) return t;
        }
        return null;
    }

    public boolean istOffen() { return offen; }

    public String getSchluesselName() {
        return schluessel != null ? schluessel.getName() : "";
    }
}
