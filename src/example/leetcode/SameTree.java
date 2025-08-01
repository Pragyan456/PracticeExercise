package example.leetcode;

public class SameTree {
    /*
        Given the roots of two binary trees p and q, write a function to check if they are the same or not.
        Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

        Example 1:
        Input: p = [1,2,3], q = [1,2,3]     Output: true

        Example 2:
        Input: p = [1,2], q = [1,null,2]    Output: false

        Example 3:
        Input: p = [1,2,1], q = [1,1,2]     Output: false
     */

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        // Recursive approach
        // return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
        // Iterative approach
        // Stack<TreeNode> stack = new Stack<>();
        // stack.push(p);
        // stack.push(q);
        // while (!stack.isEmpty()) {
        //     TreeNode nodeP = stack.pop();
        //     TreeNode nodeQ = stack.pop();
        //     if (nodeP == null && nodeQ == null) {
        //         continue;
        //     }
        //     if (nodeP == null || nodeQ == null || nodeP.val!= nodeQ.val) {
        //         return false;
        //     }
        //     stack.push(nodeP.right);
        //     stack.push(nodeQ.right);
        //     stack.push(nodeP.left);
        //     stack.push(nodeQ.left);
        // }
        // return true;
        // Iterative approach with a queue

        // Queue<TreeNode> queue = new LinkedList<>();
        // queue.offer(p);
        // queue.offer(q);
        // while (!queue.isEmpty()) {
        //     TreeNode nodeP = queue.poll();
        //     TreeNode nodeQ = queue.poll();
        //     if (nodeP == null && nodeQ == null) {
        //         continue;
        //     }
        //     if (nodeP == null || nodeQ == null || nodeP.val!= nodeQ.val) {
        //         return false;
        //     }
        //     queue.offer(nodeP.left);
        //     queue.offer(nodeQ.left);
        //     queue.offer(nodeP.right);
        //     queue.offer(nodeQ.right);
        // }
        // return true;
        // Iterative approach with a queue and constant space (O(1))
        // while (p != null && q != null) {
        //     if (p.val != q.val) {
        //         return false;
        //     }


        //     p = p.left;
    }

    public static void main(String[] args) {
        SameTree sameTree = new SameTree();
        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        System.out.println(sameTree.isSameTree(p, q)); // Output: true

        TreeNode p2 = new TreeNode(1);
        p2.left = new TreeNode(2);

        TreeNode q2 = new TreeNode(1);
        q2.right = new TreeNode(2);

        System.out.println(sameTree.isSameTree(p2, q2)); // Output: false
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }


}
