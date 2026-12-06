public class StringReplacebasic {
    public String replace(String input, String source, String target) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            if (input.startsWith(source, i)) {
                sb.append(target);
                i += source.length();
            } else {
                sb.append(input.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }
}
