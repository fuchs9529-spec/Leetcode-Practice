/*
Given a binary tree, count the number of nodes in each node’s left subtree, and store it in the numNodesLeft field.

        Examples

 

        1(6)

        /          \

        2(3)        3(0)

        /      \

        4(1)     5(0)

        /        \        \

        6(0)     7(0)   8(0)

The numNodesLeft is shown in parentheses.
*/

/*# Definition for a binary tree node with field to store # of nodes in its left child.
        # class TreeNodeLeft:
        #   def __init__(self, x):
        #     self.val = x
#     self.left = None
#     self.right = None
#     self.numNodesLeft = 0
*/
public class StoreNumberOfNodesInLeftSubtree {
    public void numNodesLeft(TreeNodeLeft root) {

        countNodes(root);

        // Write your solution here
    }
    private int countNodes(TreeNodeLeft root) {
        if (root == null) {
            return 0;
        }
        int numleft = countNodes(root.left);
        root.numNodesLeft = numleft;
        int numright = countNodes(root.right);

        return numleft + numright + 1;
    }


}
