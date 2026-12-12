class Solution {
    public String removeDuplicateLetters(String s) {
        int[] last = new int[128];
        boolean[] seen = new boolean[128];
        for (int i = 0; i < s.length(); i++) last[s.charAt(i)] = i;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (seen[c]) continue;
            while (sb.length() > 0 && sb.charAt(sb.length() - 1) > c && last[sb.charAt(sb.length() - 1)] > i) {
                seen[sb.charAt(sb.length() - 1)] = false;
                sb.deleteCharAt(sb.length() - 1);
            }
            sb.append(c);
            seen[c] = true;
        }
        return sb.toString();
    }
}
