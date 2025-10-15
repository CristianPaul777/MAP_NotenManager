package NotenManager;

import java.util.Arrays;

public class NotenManager {
    public int[] getNichtAusreichendeNoten(int[] noten) {
        return Arrays.stream(noten).filter(n -> n < 40).toArray();
    }

    public double getDurchschnitt(int[] noten) {
        return Math.round(Arrays.stream(noten).average().orElse(0) * 100.0) / 100.0;
    }

    public int[] getAbgerundeteNoten(int[] noten) {
        int[] r = new int[noten.length];
        for (int i = 0; i < noten.length; i++) {
            int n = noten[i];
            if (n >= 38) {
                int next = ((n / 5) + 1) * 5;
                if (next - n < 3) n = next;
            }
            r[i] = n;
        }
        return r;
    }

    public int getMaxAbgerundeteNote(int[] noten) {
        return Arrays.stream(getAbgerundeteNoten(noten)).max().orElse(0);
    }
}

