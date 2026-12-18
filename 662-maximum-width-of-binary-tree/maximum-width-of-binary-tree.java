/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */


import java.util.*;

class Solution {

    static class NodeIndex {
        TreeNode node;
        int index;

        NodeIndex(TreeNode node, int index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Queue<NodeIndex> q = new LinkedList<>();
        q.add(new NodeIndex(root, 0));

        int maxwidth = 0;

        while (!q.isEmpty()) {

            int size = q.size();
            int min = q.peek().index;

            int first = 0;
            int last = 0;

            for (int i = 0; i < size; i++) {

                NodeIndex p = q.poll();

                TreeNode node = p.node;
                int currIndex = p.index - min;

                if (i == 0) {
                    first = currIndex;
                }

                if (i == size - 1) {
                    last = currIndex;
                }

                if (node.left != null) {
                    q.add(new NodeIndex(node.left, 2 * currIndex + 1));
                }

                if (node.right != null) {
                    q.add(new NodeIndex(node.right, 2 * currIndex + 2));
                }
            }

            maxwidth = Math.max(maxwidth, last - first + 1);
        }

        return maxwidth;
    }
}

