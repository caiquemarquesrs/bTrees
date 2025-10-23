public class BTree {
    private BTreeNode root;
    private int t;

    public BTree(int t) {
        this.root = null;
        this.t = t;
    }

    public void traverse() {
        if (root != null) root.traverse();
    }

    public IndexEntry search(int k) {
        return (root == null) ? null : root.search(k);
    }

    public void insert(IndexEntry e) {
        if (root == null) {
            root = new BTreeNode(t, true);
            root.entries[0] = e;
            root.n = 1;
        } else {
            if (root.n == 2 * t - 1) {
                BTreeNode s = new BTreeNode(t, false);
                s.C[0] = root;
                s.splitChild(0, root);
                int i = 0;
                if (s.entries[0].key < e.key) {
                    i++;
                }
                s.C[i].insertNonFull(e);
                root = s;
            } else {
                root.insertNonFull(e);
            }
        }
    }
}