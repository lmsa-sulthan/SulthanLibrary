import SulthanLibrary.tree.SulthanBinaryTree;

public class MainTree {
    public static void main(String[] args) {
        SulthanBinaryTree<Integer> tree = new SulthanBinaryTree<>();

        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }

        System.out.println("Level-order : " + tree.levelOrder());
        System.out.println("Preorder    : " + tree.preorder());
        System.out.println("Inorder     : " + tree.inorder());
        System.out.println("Postorder   : " + tree.postorder());
        System.out.println("Size        : " + tree.size());
        System.out.println("Height      : " + tree.height());
        System.out.println("Leaf count  : " + tree.countLeaves());
        System.out.println("contains(5) : " + tree.contains(5));
        System.out.println("contains(99): " + tree.contains(99));

        tree.clear();
        System.out.println("After clear : size=" + tree.size() + ", empty=" + tree.isEmpty() + ", height=" + tree.height());

        tree.insert(10);
        tree.insert(20);
        System.out.println("Reused tree : " + tree.levelOrder() + ", leaves=" + tree.countLeaves());

        SulthanBinaryTree<String> words = new SulthanBinaryTree<>();
        words.insert("Root");
        words.insert("Left");
        words.insert("Right");
        System.out.println("String tree : " + words.inorder());
    }
}
