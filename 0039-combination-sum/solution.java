class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> al = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        combination(candidates, target, al, 0, stack);
        return al;
    }

    public void store(int[] candidates, int target, int index, Stack<Integer> stack, List<List<Integer>> al) {
        stack.push(candidates[index]);
        combination(candidates, target - candidates[index], al, index, stack);
        stack.pop();

    }

    public void combination(int[] candidates, int target, List<List<Integer>> al, int index, Stack<Integer> stack) {

        if (target == 0) {
            al.add(new ArrayList<>(stack));
            return;
        }
        if (index == candidates.length || target < 0) {
            return;
        }
        //store(candidates,target,index,stack);
        combination(candidates, target, al, index + 1, stack);
        store(candidates, target, index, stack, al);

    }
}
