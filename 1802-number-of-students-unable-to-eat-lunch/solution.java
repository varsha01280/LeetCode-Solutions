class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int cir=0;
        int squ=0;
        for(int student:students){
            if(student==0){
                cir++;
            }
            else{
                squ++;
            }
        }
        for(int i=0;i<sandwiches.length;i++){
            if(sandwiches[i]==0){
                if(cir>0){
                    cir--;
                }
                else{
                    break;
                }
            }
            if(sandwiches[i]==1){
                if(squ>0){
                    squ--;
                }
                else{
                    break;
                }
            }
        }
        return cir+squ;
    }
}
