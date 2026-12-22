package jumpr;

/** Die Waffen aus den Kisten im Bosslevel und ihr Schaden. */
public enum Waffe {

    KEINE(0),
    /** Zwei Schwerter mit gespaltener Spitze: doppelt so stark wie ein Sprung. */
    SCHWERTER(2),
    /** Ein Treffer besiegt auch den Boss. */
    BAZOOKA(1000);

    public final int schaden;

    Waffe(int schaden) {
        this.schaden = schaden;
    }
}
