import java.util.Locale;

/**
 * Answer-comparison rules shared by the question types: normalization
 * (trim, collapse whitespace, ignore case) plus optional typo tolerance
 * based on Damerau-Levenshtein distance. Short answers (under 5 chars)
 * never get fuzzy matching so things like "man" can't pass for "main".
 */
public final class AnswerRules {
    private AnswerRules() {
    }

    public static String normalize(String answer) {
        return answer == null ? "" : answer.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }

    // Exact normalized match, or a close-enough typo when lenient.
    public static boolean matches(String expected, String actual, boolean lenient) {
        String normalizedActual = normalize(actual);
        if (normalizedActual.isEmpty()) {
            return false;
        }
        if (expected.equals(normalizedActual)) {
            return true;
        }
        return lenient && isTypo(expected, normalizedActual);
    }

    // Fuzzy match only for reasonably long answers, where a typo is
    // unambiguous: distance 1 for 5-9 chars, distance 2 for 10+.
    private static boolean isTypo(String expected, String actual) {
        int minLength = Math.min(expected.length(), actual.length());
        if (minLength < 5) {
            return false;
        }
        int allowed = minLength >= 10 ? 2 : 1;
        return damerauLevenshtein(expected, actual) <= allowed;
    }

    // Damerau-Levenshtein (optimal string alignment): like Levenshtein but
    // a transposed pair of chars counts as one edit.
    static int damerauLevenshtein(String a, String b) {
        int[][] d = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) {
            d[i][0] = i;
        }
        for (int j = 0; j <= b.length(); j++) {
            d[0][j] = j;
        }
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                d[i][j] = Math.min(Math.min(d[i - 1][j] + 1, d[i][j - 1] + 1), d[i - 1][j - 1] + cost);
                if (i > 1 && j > 1
                        && a.charAt(i - 1) == b.charAt(j - 2)
                        && a.charAt(i - 2) == b.charAt(j - 1)) {
                    d[i][j] = Math.min(d[i][j], d[i - 2][j - 2] + 1);
                }
            }
        }
        return d[a.length()][b.length()];
    }
}
