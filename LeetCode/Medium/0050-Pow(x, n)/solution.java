class Solution {
    public double myPow(double x, int n) {
        double pow = 1;
        if(n == 0) return 1;
        boolean flag = false;
        if(n == Integer.MIN_VALUE) {
            if(x == 1 || x == -1) return 1;
            else return 0;
        }
        if(n < 0){
            n = -n;
            flag = true;
        }
        while(n > 1){
            if(n % 2 == 0){
                n /= 2;
                x = x * x;
            }
            else{
                n--;
                pow *= x;
            }
        }
        pow *= x;
        if(flag == true) pow = 1 / pow;
        return pow;
    }
}


//2 ^ 4 -----> 2 -> 4 ^ 2 -------> 16 ^ 1 ----------> 16
//2 ^ 5 ------> 2 