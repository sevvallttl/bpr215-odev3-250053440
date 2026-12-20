public class ContactTree {
    private TreeNode root;
    private int visitedNodes;

    public ContactTree() {
        this.root = null;
        this.visitedNodes = 0;
    }

    public boolean insert(Contact contact) {
        if (contact == null) {
            return false;
        }
        int previousSize = size();
        root = insertRecursive(root, contact);
        return size() > previousSize;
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

    public Contact find(String name) {
        if (name == null) {
            return null;
        }
        visitedNodes = 0;
        Contact result = findRecursive(root, name);
        System.out.println("Aranan: " + name + " | Bakılan düğüm sayısı: " + visitedNodes);
        return result;
    }

    private Contact findRecursive(TreeNode current, String name) {
        if (current == null) {
            return null;
        }

        visitedNodes++;
        int comparison = name.compareTo(current.contact.getName());
        if (comparison == 0) {
            return current.contact;
        } else if (comparison < 0) {
            return findRecursive(current.left, name);
        } else {
            return findRecursive(current.right, name);
        }
    }

    public int getLastVisitedNodes() {
        return visitedNodes;
    }

    public boolean delete(String name) {
        if (name == null) {
            return false;
        }
        int previousSize = size();
        root = deleteRecursive(root, name);
        return size() < previousSize;
    }

    private TreeNode deleteRecursive(TreeNode current, String name) {
        if (current == null) {
            return null;
        }

        int comparison = name.compareTo(current.contact.getName());
        if (comparison < 0) {
            current.left = deleteRecursive(current.left, name);
        } else if (comparison > 0) {
            current.right = deleteRecursive(current.right, name);
        } else {
            if (current.left == null && current.right == null) {
                return null;
            }
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }
            TreeNode smallestInRight = findMinNode(current.right);
            current.contact = smallestInRight.contact;
            current.right = deleteRecursive(current.right, smallestInRight.contact.getName());
        }
        return current;
    }

    private TreeNode findMinNode(TreeNode node) {
        TreeNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void printInOrder() {
        printInOrderRecursive(root);
    }

    private void printInOrderRecursive(TreeNode current) {
        if (current == null) {
            return;
        }
        printInOrderRecursive(current.left);
        System.out.println(current.contact);
        printInOrderRecursive(current.right);
    }

    public void printPreOrder() {
        printPreOrderRecursive(root);
    }

    private void printPreOrderRecursive(TreeNode current) {
        if (current == null) {
            return;
        }
        System.out.println(current.contact);
        printPreOrderRecursive(current.left);
        printPreOrderRecursive(current.right);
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
        if (prefix == null) {
            return;
        }
        printByPrefixRecursive(root, prefix);
    }

    private void printByPrefixRecursive(TreeNode current, String prefix) {
        if (current == null) {
            return;
        }
        printByPrefixRecursive(current.left, prefix);
        if (current.contact.getName().startsWith(prefix)) {
            System.out.println(current.contact);
        }
        printByPrefixRecursive(current.right, prefix);
    }
}