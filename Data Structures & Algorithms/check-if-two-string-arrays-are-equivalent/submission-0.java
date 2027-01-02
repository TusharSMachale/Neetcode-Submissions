class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String string1 = "";
        String string2 = "";

        for(String a : word1){
            string1 += a;
        }
        for(String b : word2){
            string2 += b;
        }
        return string1.equals(string2);
    }
}
