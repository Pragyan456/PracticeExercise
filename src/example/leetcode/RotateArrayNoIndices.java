package example.leetcode;

import java.util.Arrays;

public class RotateArrayNoIndices {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        Solution solution = new Solution();
        System.out.println(Arrays.toString(solution.rotate(array, 1)));
        System.out.println(Arrays.toString(solution.rotate(array, 2)));
        System.out.println(Arrays.toString(solution.rotate(array, 3)));
    }

    static class Solution {

        static class Node {
            int value;
            Node next;

            Node(int value, Node next) {
                this.value = value;
                this.next = next;
            }
        }

        private Node createList(int[] array) {
            Node root = new Node(array[0], null);
            Node prev = root;
            for (int i = 1; i < array.length; i++) {
                Node node = new Node(array[i], null);
                prev.next = node;
                prev = node;
            }
            prev.next = root;
            return root;
        }

        private int[] getRotated(Node listRoot, int k, int size) {
            Node rotatedStart = listRoot;
            for (int i = 0; i < size - k; i++) {
                rotatedStart = rotatedStart.next;
            }
            int[] result = new int[size];
            for (int i = 0; i < size; i++) {
                result[i] = rotatedStart.value;
                rotatedStart = rotatedStart.next;
            }
            return result;
        }

        public int[] rotate(int[] array, int k) {
            Node list = createList(array);
            return getRotated(list, k, array.length);
        }
    }
}
