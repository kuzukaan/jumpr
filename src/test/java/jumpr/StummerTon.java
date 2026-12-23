package jumpr;

/** Ein Ton für die Tests: Er spielt nichts ab, merkt sich aber den letzten Effekt. */
class StummerTon extends Ton {

    String letzter = "";

    StummerTon() {
        super(new Einstellungen());
    }

    @Override
    public void spiele(String name) {
        letzter = name;
    }
}
