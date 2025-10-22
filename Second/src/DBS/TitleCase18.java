package DBS;

public class TitleCase18 {
    public static void main(String[] args) {
        String i = "the quick brown fox jumps over the lazy dog.";
        String[] parts = i.split(" ");
        StringBuilder result = new StringBuilder();

        for (String part : parts) {
            if (part.length() > 0) {
                String word = part.substring(0, 1).toUpperCase() + part.substring(1).toLowerCase();
                result.append(word).append(" ");
            }
        }

        String titleCased = result.toString().trim();
        System.out.println(titleCased);
    }
}
