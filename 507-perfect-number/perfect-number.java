class Solution {
    public boolean checkPerfectNumber(int num) {
                int per = 0;
        for(int i = 1; i < num; i++){
            if( num % i == 0){
                per = per + i;
            }
        }
        if( per == num){
            return true;
        }
        else{
            return false;
        }
    }

}