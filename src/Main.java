public class Main {
    public static void main(String[] args) {
        String tekst = " Danas je 16.12.2026. ";

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        String velika = tekst.toUpperCase();
        String[] znakovi = velika.split("");

        for (String s : znakovi) {
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZČĆŠŽĐ".indexOf(s) != -1) {
                slova++;
            } else if ("0123456789".indexOf(s) != -1) {
                brojevi++;
            } else {
                ostali++;
            }
        }

        System.out.println("Slova: " + slova);
        System.out.println("Brojevi: " + brojevi);
        System.out.println("Ostali znakovi: " + ostali);
    }
}