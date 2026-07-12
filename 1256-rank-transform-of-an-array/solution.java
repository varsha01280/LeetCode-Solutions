class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int[] sortedarr=arr.clone();
        Arrays.sort(sortedarr);
        HashMap<Integer, Integer> rankmap=new HashMap<>();
        int rank=1;
        for(int num:sortedarr){
            if(!rankmap.containsKey(num)){
                rankmap.put(num,rank);
                rank++;
            }
        }
        int[] result=new int[n];
        for(int i=0;i<n;i++){
            result[i]=rankmap.get(arr[i]);
        }
        return result;
    }
}
