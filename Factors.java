public class Factors {    
    public static boolean areFactors(int n, int[] factors) {
        for (int a : factors) {
            if (n % a != 0) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        int[] test1 = {2, 3, 5};
        System.out.println("Are {2, 3, 5} factors of 30? " + areFactors(30, test1));
       
    }
}