class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder parent = new StringBuilder();

        for (String word : words) {
            parent.append(word);

            if (parent.length() > s.length()) {
                return false;
            }

            if (parent.length() == s.length()) {
                return parent.toString().equals(s);
            }
        }

        return false;
    }
}