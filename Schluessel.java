/**
 * Gemeinsamer Typ für alle Schlüsselarten (Code-, Rätsel-, Farb-, Generalschlüssel).
 */
public interface Schluessel {
    String getName();
    boolean istBenutzbar();
    void benutzen();
}
