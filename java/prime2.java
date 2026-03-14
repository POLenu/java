public class prime2 {

    
    public static void main(String[] args) {
       for(int i =0 ;i<50;i++){
           prime(i); 
       }

    }

    public static void prime(int n) {
        boolean isPrime = true;
        if (n <= 1) {
            isPrime = false;
        } else {
            
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break; 
                }
            }
        }

        if (isPrime) {
            System.out.println(n );
      
    }
    }}