package tree;

/**
 * @author smagdum
 * Problem - https://www.geeksforgeeks.org/problems/diameter-of-binary-tree/1
 * Video 63
 */
public class DiameterOfBinaryTree {
	int max = Integer.MIN_VALUE;
    int getDiameter(Node root){
        if(root == null){
            return 0;
        }
        
        int left = getDiameter(root.left);
        int right = getDiameter(root.right);
        
        int height = left+right;
        max = Math.max(height, max);
        return 1 + Math.max(left, right);
        
    }
    
    int diameter(Node root) {
        getDiameter(root);
        
        return max;
    }
}
