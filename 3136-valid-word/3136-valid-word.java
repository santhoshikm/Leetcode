class Solution {
    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }
        char[] ch = word.toCharArray();
        boolean hasVowel = false;
        boolean hasConsonant = false;

        for (int i = 0; i < ch.length; i++) {
            char c = ch[i];

            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                    c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            } else if (c >= '0' && c <= '9') {
               
            } else {
                
                return false;
            }
        }
        return hasVowel && hasConsonant;
    }
}