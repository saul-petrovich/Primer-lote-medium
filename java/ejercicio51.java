class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode inicio = new ListNode(0);
        ListNode ultimo = inicio;
        int acarreo = 0;

        while (l1 != null || l2 != null || acarreo == 1) {
            int suma = acarreo;

            if (l1 != null) {
                suma = suma + l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                suma = suma + l2.val;
                l2 = l2.next;
            }

            ultimo.next = new ListNode(suma % 10);
            ultimo = ultimo.next;
            acarreo = suma / 10;
        }

        return inicio.next;
    }
}
