class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder str = new StringBuilder();

        // Step 1: Convert to lowercase and remove special characters
        for (int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if (Character.isLetterOrDigit(ch)) {
                str.append(ch);
            }
        }

        // Step 2: Reverse the cleaned string
        String rev = str.reverse().toString();

        // Step 3: Compare
        return str.reverse().toString().equals(rev);
    }
}