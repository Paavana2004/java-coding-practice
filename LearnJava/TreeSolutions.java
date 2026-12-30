public class TreeSolutions {
    public static void main(String[] args) {
        TreeNode root = createABinaryTree();
        System.out.println("-------------------|In-order|----------------");
        printTreeinInOrder(root);

        System.out.println();

        System.out.println("-------------------|Pre-order|----------------");
        printTreeinPreOrder(root);

        System.out.println();

        System.out.println("-------------------|Post-order|----------------");
        printTreeinPostOrder(root);

        System.out.println();

        int totalCountOfNodesinTree = getCountOfNodes(root);
        System.out.println("Count Of Nodes in a Tree is : " + totalCountOfNodesinTree);

        System.out.println();

        int badCodeCount = getCountOfNodesBadCode(root);
        System.out.println("Bad Code Count of Nodes :" + badCodeCount);

        boolean result = checkWhetherTheKeyisPresent(root, 90);
        System.out.println("Is Key Present in the Tree :" + result);

        int max = getMax(root);
        System.out.println("The maximum Node is :" + max);

        int min = getMinimum(root);
        System.out.println("The minimum Node is :" + min);

        int sum = getSumOfNodes(root);
        System.out.println("the sum of all nodes : " + sum);
    }

    public static TreeNode createABinaryTree() {
        TreeNode root = new TreeNode(10);

        // Children of Root
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // Children of First Left child
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        // Children of First Right Child
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);

        return root;
    }

    public static void printTreeBadCode(TreeNode root) {
        System.out.println(root.data);

        System.out.println();

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println();

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println();

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);

    }

    public static void printTreeinPreOrder(TreeNode root) {

        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");

        printTreeinPreOrder(root.left);
        printTreeinPreOrder(root.right);

    }

    public static void printTreeinPostOrder(TreeNode root) {

        if (root == null) {
            return;
        }

        printTreeinPostOrder(root.left);
        printTreeinPostOrder(root.right);
        System.out.print(root.data + " ");

    }

    public static void printTreeinInOrder(TreeNode root) {

        if (root == null) {
            return;
        }

        printTreeinInOrder(root.left);
        System.out.print(root.data + " ");
        printTreeinInOrder(root.right);

    }

    public static int getCountOfNodes(TreeNode root) {
        // Base Condition
        if (root == null) {
            return 0;
        }

        // First i will take count of left subtree
        int leftSubTreeCount = getCountOfNodes(root.left);

        // Then i will take count of right subtree
        int rightSubTreeCount = getCountOfNodes(root.right);

        int myCount = 1;
        int totalCountOfNodes = myCount + leftSubTreeCount + rightSubTreeCount;

        return totalCountOfNodes;
    }

    public static int getCountOfNodesBadCode(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return getCountOfNodesBadCode(root.left) + getCountOfNodesBadCode(root.right) + 1;
    }

    public static boolean checkWhetherTheKeyisPresent(TreeNode root, int key) {
        // base condition
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        boolean leftSubTree = checkWhetherTheKeyisPresent(root.left, key);
        boolean rightSubTree = checkWhetherTheKeyisPresent(root.right, key);

        boolean finalResult = leftSubTree || rightSubTree;

        return finalResult;
    }

    static int getMax(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        int leftSubTree = getMax(root.left);
        int rightSubTree = getMax(root.right);

        int max = root.data;
        if (leftSubTree > max) {
            max = leftSubTree;
        }
        if (rightSubTree > max) {
            max = rightSubTree;
        }

        return max;
    }

    static int getMinimum(TreeNode root) {
        if (root == null) {
            return Integer.MAX_VALUE;
        }
        int leftSubTree = getMinimum(root.left);
        int rightSubTree = getMinimum(root.right);

        int min = root.data;
        if (leftSubTree < min) {
            min = leftSubTree;
        }
        if (rightSubTree < min) {
            min = rightSubTree;
        }
        return min;
    }

    static int getSumOfNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftSubTree = getSumOfNodes(root.left);
        int rightSubTree = getSumOfNodes(root.right);

        int sum = root.data + leftSubTree + rightSubTree;
        return sum;
    }
}
