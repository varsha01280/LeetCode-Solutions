/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     struct TreeNode *left;
 *     struct TreeNode *right;
 * };
 */
bool isSameTree(struct TreeNode* p, struct TreeNode* q) {
        if (p == NULL && q == NULL)
        return true;

    // If one is NULL and the other is not, trees differ
    if (p == NULL || q == NULL)
        return false;

    // If values differ, trees are not same
    if (p->val != q->val)
        return false;

    // Recursively check left and right subtrees
    return isSameTree(p->left, q->left) &&
           isSameTree(p->right, q->right);
}
