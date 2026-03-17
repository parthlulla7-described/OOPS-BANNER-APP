public class OOPSBannerApp {

    // Method for letter O
    static String[] getOPattern() {
        return new String[]{
            String.join(" ", "  ***  "),
            String.join(" ", " ** ** "),
            String.join(" ", "**   **"),
            String.join(" ", "**   **"),
            String.join(" ", "**   **"),
            String.join(" ", " ** ** "),
            String.join(" ", "  ***  ")
        };
    }

    // Method for letter P
    static String[] getPPattern() {
        return new String[]{
            String.join(" ", "***** "),
            String.join(" ", "**  **"),
            String.join(" ", "**  **"),
            String.join(" ", "***** "),
            String.join(" ", "**    "),
            String.join(" ", "**    "),
            String.join(" ", "**    ")
        };
    }

    // Method for letter S
    static String[] getSPattern() {
        return new String[]{
            String.join(" ", " *****"),
            String.join(" ", "**    "),
            String.join(" ", "**    "),
            String.join(" ", " **** "),
            String.join(" ", "    **"),
            String.join(" ", "    **"),
            String.join(" ", "***** ")
        };
    }

    public static void main(String[] args) {

        String[] o = getOPattern();
        String[] p = getPPattern();
        String[] s = getSPattern();

        // Print O O P S
        for (int i = 0; i < 7; i++) {
            System.out.println(o[i] + " " + o[i] + " " + p[i] + " " + s[i]);
        }
    }
}