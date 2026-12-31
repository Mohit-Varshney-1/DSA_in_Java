class Solution {
    public boolean isPerfectSquare(int num) {
        if(num < 0){
            return false;
        }
        for(int i = 1; i <= num / i; i++){
            if(i*i == num){
                return true;
            }
        }
        if(num == 0){
            return true;
      }  
      return false;
    }
}