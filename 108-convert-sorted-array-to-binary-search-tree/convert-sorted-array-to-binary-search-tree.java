class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
       int n= nums.length;
       return con(nums,0,n-1);

    }
     public TreeNode con(int[] nums,int l,int h){
        if(l>h) return null;
        int mid= (l+h)/2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left= con(nums,l,mid-1);
        root.right= con(nums,mid+1,h);

        return root;

     }
}