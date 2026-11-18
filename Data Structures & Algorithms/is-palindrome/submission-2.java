class Solution {
    public boolean isPalindrome(String s) {
        
        //Clean String First
        String cleanedString = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        StringBuilder stringBuilderString = new StringBuilder(cleanedString);
        
        stringBuilderString.reverse();

        String reversedConvertedString = stringBuilderString.toString();

        if (reversedConvertedString.equals(cleanedString)) {

            return true;
        }

        return false;
    }
}
