package androidx.compose.foundation.layout;

public class Arrangement {
    public static final Arrangement INSTANCE = new Arrangement();

    private Arrangement() {
    }

    public Vertical getTop() {
        return null;
    }

    public Horizontal getStart() {
        return null;
    }

    public interface Vertical {
    }

    public interface Horizontal {
    }
}
