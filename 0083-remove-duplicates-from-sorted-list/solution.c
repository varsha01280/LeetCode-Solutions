/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* deleteDuplicates(struct ListNode* head) {
        struct ListNode* current = head;

    // Traverse the list
    while (current != NULL && current->next != NULL) {
        // If current value equals next value, skip the next node
        if (current->val == current->next->val) {
            current->next = current->next->next;
        } else {
            // Move forward
            current = current->next;
        }
    }
    
    return head;
}
