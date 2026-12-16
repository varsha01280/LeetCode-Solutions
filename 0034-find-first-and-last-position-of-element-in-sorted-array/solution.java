class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr=new int[2];
        Arrays.fill(arr,-1);
        arr[0]=findValue(nums,target,true);
        if(arr[0]!=-1){
            arr[1]=findValue(nums,target,false);
        }
        return arr;
    }
    public int findValue(int[] nums, int target, boolean isFirst){
        int left=0,right=nums.length-1;
        int bound=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                bound=mid;
                if(isFirst){
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return bound;

        }

    }
