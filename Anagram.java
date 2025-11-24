public class Anagram {    
    public static int[] letterHist(String str) {
        int[] counts = new int[26];        
        for (int i = 0; i < str.length(); i++) {
            String piece = str.substring(i, i + 1);        
            if (piece.compareTo("a") >= 0 && piece.compareTo("z") <= 0) {
                int pos = piece.codePointAt(0) - 97;
                counts[pos] = counts[pos] + 1;
            }
        }        
        return counts;
    }    
    public static boolean isAnagram(String a, String b) {
        int[] aH = letterHist(a.toLowerCase());
        int[] bH = letterHist(b.toLowerCase());        
        for (int i = 0; i < aH.length; i++) {
            if (aH[i] != bH[i]) return false;
        }        
        return true;
    }    
    public static void main(String[] args) {
        System.out.println(isAnagram("stop","pots"));
        System.out.println(isAnagram("allen downey","well annoyed"));
        System.out.println(isAnagram("christopher mayfield","hi prof the camel is dry"));
        System.out.println(isAnagram("hello","works"));
    }
}