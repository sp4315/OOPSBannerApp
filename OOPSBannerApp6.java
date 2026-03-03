public class BannerOOPS {

    public static void main(String[] args) {

        // Call methods once
        String[] o1 = buildO();
        String[] o2 = buildO();
        String[] p = buildP();
        String[] s = buildS();

        // Build banner at declaration
        String[] banner = {
                String.join("   ", o1[0], o2[0], p[0], s[0]),
                String.join("   ", o1[1], o2[1], p[1], s[1]),
                String.join("   ", o1[2], o2[2], p[2], s[2]),
                String.join("   ", o1[3], o2[3], p[3], s[3]),
                String.join("   ", o1[4], o2[4], p[4], s[4]),
                String.join("   ", o1[5], o2[5], p[5], s[5]),
                String.join("   ", o1[6], o2[6], p[6], s[6])
        };

        // Enhanced for-loop to print
        for (String line : banner) {
            System.out.println(line);
        }
    }

    public static String[] buildO() {
        return new String[]{
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        };
    }

    public static String[] buildP() {
        return new String[]{
                "*******  ",
                "*      * ",
                "*      * ",
                "*******  ",
                "*        ",
                "*        ",
                "*        "
        };
    }

    public static String[] buildS() {
        return new String[]{
                "  *****  ",
                " *     * ",
                "*        ",
                "  *****  ",
                "        *",
                " *     * ",
                "  *****  "
        };
    }
}