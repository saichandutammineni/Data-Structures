/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {

    private boolean allSame(int[][] grid, int i, int j, int side){
        for(int x=i;x<i+side;x++){
            for(int y=j;y<j+side;y++){
                if(grid[x][y]!=grid[i][j]){
                    return false;
                }
            }
        }

        return true;
    }
    
    private Node build(int[][] grid, int i, int j, int side){
        if(allSame(grid, i, j, side)){
            return new Node(grid[i][j]==1 ? true : false, true);
        }

        Node root=new Node();
        root.topLeft=build(grid, i, j, side/2);
        root.topRight=build(grid, i, j+side/2, side/2);
        root.bottomLeft=build(grid, i+side/2, j, side/2);
        root.bottomRight=build(grid, i+side/2, j+side/2, side/2);
        return root;
    }
    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length);
    }
}