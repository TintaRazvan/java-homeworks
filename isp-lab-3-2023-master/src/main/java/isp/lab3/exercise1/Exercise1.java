package isp.lab3.exercise1;

public class Exercise1 {
    public static void main(String[] args) {
        Tree tree = new Tree();
        System.out.println(tree.toString());
        tree.grow(-1);
        System.out.println(tree);
        tree.grow(5);
        System.out.println(tree);
    }
}
