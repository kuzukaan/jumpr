package jumpr;

/**
 * Wie eine Figur gerade dasteht.
 * "schritt" geht von -1 bis 1 und bewegt Arme und Beine beim Laufen.
 */
public record Pose(double schritt, boolean springt, boolean greiftAn) {

    public static final Pose STEHT = new Pose(0, false, false);
}
