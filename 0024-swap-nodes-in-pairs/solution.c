/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* swapPairs(struct ListNode* head) {
      if (!head || !head->next)
        return head;

    struct ListNode* prev = NULL;
    struct ListNode* curr = head;
    struct ListNode* newHead = head->next;   // After first swap, second node becomes head

    while (curr && curr->next) {
        struct ListNode* next = curr->next;
        struct ListNode* nextPair = next->next;

        // Swap
        next->next = curr;
        curr->next = nextPair;

        // Link previous pair to new head of swapped pair
        if (prev)
            prev->next = next;

        // Move prev and curr forward
        prev = curr;
        curr = nextPair;
    }

    return newHead;
}
