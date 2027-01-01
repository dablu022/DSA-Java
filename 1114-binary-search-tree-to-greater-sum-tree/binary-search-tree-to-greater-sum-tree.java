class Solution {
    static int sum;

    public TreeNode bstToGst(TreeNode root) {
   sum=0;
   rev(root);

   return root;
    }

    public void rev(TreeNode root) {
        if (root == null)return;
        rev(root.right);
        sum += root.val;
        root.val = sum;
        rev(root.left);

    }


}