package zehraalataşmainclass;

public class Node {

    int value;
    Node right;
    Node left;
    Node down;
    Node up;

    public Node(int value) {
        this.value = value;
        this.right = null;
        this.left = null;
        this.down = null;
        this.up = null;
    }
}
