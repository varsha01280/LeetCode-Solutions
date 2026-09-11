class Solution {
    public int totalNumbers(int[] digits) {
        int[] count=new int[10];
        for(int digit:digits){
            count[digit]++;
        }
        int valid=0;
        for(int num=100;num<=998;num+=2){
            int ones=num%10;
            int tens=(num/10)%10;
            int hundered=(num/100);
            int[] required= new int[10];

            required[ones]++;
            required[tens]++;
            required[hundered]++;

            if(count[ones]>=required[ones] &&count[tens]>=required[tens] &&count[hundered]>=required[hundered]  ){
                valid++;
            }
        }
        return valid;
    }
}
