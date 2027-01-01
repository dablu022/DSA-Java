class Solution {
    public boolean isValidBST(TreeNode root) {
        ArrayList<Integer> ans =new ArrayList<>();
        ino(root,ans);

        for(int i=1;i<ans.size();i++){
            if(ans.get(i) <= ans.get(i-1)) return false;
            
        }
         return true;

    }
     public void ino(TreeNode root,ArrayList<Integer> ans){
        if(root==null) return;
          ino(root.left,ans);
          ans.add(root.val);
          ino(root.right,ans);
    }

}