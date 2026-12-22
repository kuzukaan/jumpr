package jumpr;

/** Die Werte aus dem Screen "Optionen". */
public class Einstellungen {

    public int musik;
    public int effekte;
    public boolean vollbild;
    public String sprache;

    public Einstellungen() {
        setzeStandard();
    }

    public void setzeStandard() {
        musik = 70;
        effekte = 80;
        vollbild = false;
        sprache = "de";
    }
}
