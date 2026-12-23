package jumpr;

/** Die Waffen aus den Bosskämpfen, ihr Schaden und wie weit sie in Pixel reichen. */
public enum Waffe {

    KEINE(0, 0),
    /** Zwei Schwerter mit gespaltener Spitze: doppelt so stark wie ein Sprung. */
    SCHWERTER(2, 60),
    /** Ein Treffer besiegt auch den Schlächter. Die Rakete fliegt, deshalb braucht sie keine Reichweite. */
    BAZOOKA(1000, 0),
    /** Fällt im Kampf gegen Satan vom Himmel. */
    GOETTERSCHWERT(5, 115);

    public final int schaden;
    public final int reichweite;

    Waffe(int schaden, int reichweite) {
        this.schaden = schaden;
        this.reichweite = reichweite;
    }

    public boolean istSchwert() {
        return reichweite > 0;
    }
}
