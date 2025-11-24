public class LetterHistogram {    
    public static int[] letterHist(String str) {
        int[] counts = new int[26];
        String lStr = str.toLowerCase();        
        for (int i = 0; i < lStr.length(); i++) {
            String letter = lStr.substring(i, i + 1);            
            if (letter.compareTo("a") >= 0 && letter.compareTo("z") <= 0) {
                int pos = letter.codePointAt(0) - 97;
                counts[pos] = counts[pos] + 1;
            }
        }        
        return counts;
    }
    
    public static void main(String[] args) {
        String test = "Hello World";
        int[] result = letterHist(test);        
        for (int i = 0; i <result.length; i++) {
            if (result[i] > 0) {
                System.out.println((char)('a' + i) + ": " + result[i]);
            }
        }
    }
}