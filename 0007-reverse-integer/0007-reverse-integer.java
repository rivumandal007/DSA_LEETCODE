class Solution {
    public int reverse(int x) {
        int real_num = x;
        if(x >= 0){
            x = x;
        }else{
            x = x * (-1);
        }
        int reverse_num = 0;
        while(x > 0){
            int digit = x % 10;
            x = x/10;
             if (reverse_num > Integer.MAX_VALUE / 10 || 
               (reverse_num == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (reverse_num < Integer.MIN_VALUE / 10 || 
               (reverse_num == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            
            reverse_num = reverse_num * 10 + digit;
        }
        
            
       
        if(real_num >= 0){
            return reverse_num;
        }else{
            return reverse_num * (-1);
        }
    }
}