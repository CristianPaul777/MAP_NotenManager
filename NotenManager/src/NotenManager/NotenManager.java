package NotenManager;

import java.util.Arrays;

public class NotenManager {
    public int[] getNichtAusreichendeNoten(int[] noten) {
        return Arrays.stream(noten).filter(n -> n < 40).toArray();
    }

    public double getDurchschnitt(int[] noten) {
        return Math.round(Arrays.stream(noten).average().orElse(0) * 100.0) / 100.0;
    }
}
