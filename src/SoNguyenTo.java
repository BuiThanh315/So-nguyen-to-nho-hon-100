public class SoNguyenTo {
    public static void main(String[] args){
        int i = 2;
        while (i < 100){
            if (checkPrime(i)){
                System.out.print(i + " ");
            }
            i++;
        }
    }
    static boolean checkPrime (int n){
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
