package deflate;

public class LZ77 {
    public static String compressione(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            sb.append(i);

            if (sb.lastIndexOf(str.substring(i, i + 3)) != -1) {
                int lunghezza = 0;

                while (sb.lastIndexOf(str.substring(i, i + 3)) != -1) {
                    lunghezza++;
                }

                sb.append('<' + (sb.length() - i) + ',' + ' ' + lunghezza + '>');
            }
        }

        return sb.toString();
    }
}