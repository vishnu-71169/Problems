class Solution {
    //modular arithmetic
    // 1 <= n <= 10^15
    //pow function
    public long pow(long  x, long n){
        long prod = 1;
        if(n == 0) return prod;
        while(n > 1){
            if(n % 2 == 0){
                n = n / 2;
                x = ((x % mod) * (x % mod)) % mod;
            }
            else{
                n = n - 1;
                prod = ((prod % mod) * (x % mod) % mod);
            }
        }
        return ((prod % mod) * (x % mod)) % mod;
    }
    long mod = 1000000007;
    //even indices even
    //odd indices prime (2, 3, 5, 7)
    //0 indexed
    public int countGoodNumbers(long n) {
        long prod = 1;
        prod = (n % 2 == 0)
        ? ((pow(5l, n / 2) % mod) * (pow(4l, n / 2) % mod)) % mod
        : ((pow(5l, n / 2 + 1) % mod) * (pow(4l, n / 2) % mod)) % mod; 
        return (int)(prod % mod);
    }
}


//failed code (TLE)
// for(int i = 0; i < n; i++){
// if(i % 2 == 0){
//   prod = ((prod % mod) * (5 % mod)) % mod;
//  }
//  else{
//    prod = ((prod % mod) * (4 % mod)) % mod;
//  }
// }