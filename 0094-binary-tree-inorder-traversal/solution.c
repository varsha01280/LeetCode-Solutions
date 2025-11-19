/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* inorderTraversal(struct TreeNode* root, int* returnSize) {
        int* result = (int*)malloc(100 * sizeof(int));
    *returnSize = 0;

    // Stack for iterative traversal
    struct TreeNode* stack[100];
    int top = -1;

    struct TreeNode* current = root;

    while (current != NULL || top >= 0) {
        // Go to the leftmost node
        while (current != NULL) {
            stack[++top] = current;
            current = current->left;
        }

        // Process the node
        current = stack[top--];
        result[(*returnSize)++] = current->val;

        // Move to right subtree
        current = current->right;
    }

    return result;
}
