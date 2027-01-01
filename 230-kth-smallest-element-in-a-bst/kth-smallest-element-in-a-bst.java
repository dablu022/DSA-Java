class Solution {
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> ans = new ArrayList<>();
        ino(root,ans);
        return ans.get(k-1);

    }
    public void ino(TreeNode root,ArrayList<Integer> ans){
        if(root==null) return;
          ino(root.left,ans);
          ans.add(root.val);
          ino(root.right,ans);
    }
}