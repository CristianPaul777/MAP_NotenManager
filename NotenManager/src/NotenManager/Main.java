package NotenManager;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        NotenManager nm = new NotenManager();
        int[] noten = {29, 37, 38, 41, 84, 67};

        System.out.println("Nicht ausreichende Noten: " + Arrays.toString(nm.getNichtAusreichendeNoten(noten)));
        System.out.println("Durchschnitt: " + nm.getDurchschnitt(noten));
        System.out.println("Abgerundete Noten: " + Arrays.toString(nm.getAbgerundeteNoten(noten)));
        System.out.println("Max abgerundete Note: " + nm.getMaxAbgerundeteNote(noten));
    }
}