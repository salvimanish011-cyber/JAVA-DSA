class Solution {
    public int smallestNumber(int n, int t) {
        int current = n;
        while(true){
            n = current;
            int test = 1;
            while( n > 0 ){
                int digit = n % 10;
                test = test * digit;
                n = n/10;
            }
            if(test % t == 0){
                return current;
            }
            current++;
        }
    }
}