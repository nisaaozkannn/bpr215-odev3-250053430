public class ContactTree {
    private TreeNode root;
    private int visitedCount;

    public ContactTree() {
        root = null;
        visitedCount = 0;
    }

    public boolean insert(Contact contact) {
        int beforeSize = size();
        root = insertRecursive(root, contact);
        return size() > beforeSize;
    }

    private TreeNode insertRecursive(TreeNode current, Contact contact) {
        if (current == null) {
            return new TreeNode(contact);
        }

        int comparison = contact.getName().compareTo(current.contact.getName());
        if (comparison < 0) {
            current.left = insertRecursive(current.left, contact);
        } else if (comparison > 0) {
            current.right = insertRecursive(current.right, contact);
        }
        return current;
    }

    public Contact find(String targetName) {
        visitedCount = 0;
        Contact found = findRecursive(root, targetName);
        System.out.println("Arama (" + targetName + ") - bakilan dugum sayisi: " + visitedCount);
        return found;
    }

    private Contact findRecursive(TreeNode current, String targetName) {
        if (current == null) {
            return null;
        }
        visitedCount++;

        int comparison = targetName.compareTo(current.contact.getName());
        if (comparison == 0) {
            return current.contact;
        } else if (comparison < 0) {
            return findRecursive(current.left, targetName);
        } else {
            return findRecursive(current.right, targetName);
        }
    }

    public boolean delete(String targetName) {
        int beforeSize = size();
        root = deleteRecursive(root, targetName);
        return size() < beforeSize;
    }

    private TreeNode deleteRecursive(TreeNode current, String targetName) {
        if (current == null) {
            return null;
        }

        int comparison = targetName.compareTo(current.contact.getName());
        if (comparison < 0) {
            current.left = deleteRecursive(current.left, targetName);
        } else if (comparison > 0) {
            current.right = deleteRecursive(current.right, targetName);
        } else {
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            TreeNode successor = findMinNode(current.right);
            current.contact = successor.contact;
            current.right = deleteRecursive(current.right, successor.contact.getName());
        }
        return current;
    }

    private TreeNode findMinNode(TreeNode current) {
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void printInOrder() {
        System.out.println("--- Inorder ---");
        inOrderRecursive(root);
    }

    private void inOrderRecursive(TreeNode current) {
        if (current != null) {
            inOrderRecursive(current.left);
            System.out.println(current.contact);
            inOrderRecursive(current.right);
        }
    }

    public void printPreOrder() {
        System.out.println("--- Preorder ---");
        preOrderRecursive(root);
    }

    private void preOrderRecursive(TreeNode current) {
        if (current != null) {
            System.out.println(current.contact);
            preOrderRecursive(current.left);
            preOrderRecursive(current.right);
        }
    }

    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(TreeNode current) {
        if (current == null) {
            return 0;
        }
        return 1 + sizeRecursive(current.left) + sizeRecursive(current.right);
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(TreeNode current) {
        if (current == null) {
            return -1;
        }
        int leftHeight = heightRecursive(current.left);
        int rightHeight = heightRecursive(current.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void printByPrefix(String prefix) {
        System.out.println("--- Prefix: " + prefix + " ---");
        prefixRecursive(root, prefix);
    }

    private void prefixRecursive(TreeNode current, String prefix) {
        if (current != null) {
            prefixRecursive(current.left, prefix);
            if (current.contact.getName().startsWith(prefix)) {
                System.out.println(current.contact);
            }
            prefixRecursive(current.right, prefix);
        }
    }
}
