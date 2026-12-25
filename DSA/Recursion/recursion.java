public static int countDigits(int n, int c){
        if(n==0 && c==0){
            return 1;
        }
        if(n==0){
            return c;
        }
        return countDigits(n/10, c+1);
      
    }
    
 public static int ProductOfDigits(int n, int p){
        if(n==0){
             return p;
        }
        int digit=n%10;
        return ProductOfDigits(n/10, p*digit);
    }
    public static int sumOfDigits(int n, int sum){
        if(n==0 && sum==0){ return 0;}
        if(n==0){
             return sum;
        }
        int digit=n%10;
        return sumOfDigits(n/10, sum+digit);
    }
