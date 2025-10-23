public class BTreeNode {
    IndexEntry[] entries;
    int t;
    BTreeNode[] C;
    int n;
    boolean leaf;

    public BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;
        this.entries = new IndexEntry[2 * t - 1];
        this.C = new BTreeNode[2 * t];
        this.n = 0;
    }

    public void traverse() {
        int i;
        for (i = 0; i < this.n; i++) {
            if (!this.leaf) {
                C[i].traverse();
            }
            System.out.print(" " + entries[i].key);
        }
        if (!leaf) {
            C[i].traverse();
        }
    }

    public IndexEntry search(int k) {
        int i = 0;
        while (i < n && k > entries[i].key) {
            i++;
        }
        if (i < n && entries[i].key == k) {
            return entries[i];
        }
        if (leaf) {
            return null;
        }
        return C[i].search(k);
    }

    public void insertNonFull(IndexEntry e) {
        int i = n - 1;
        if (leaf) {
            while (i >= 0 && entries[i].key > e.key) {
                entries[i + 1] = entries[i];
                i--;
            }
            entries[i + 1] = e;
            n = n + 1;
        } else {
            while (i >= 0 && entries[i].key > e.key) {
                i--;
            }
            i++;
            if (C[i].n == 2 * t - 1) {
                splitChild(i, C[i]);
                if (entries[i].key < e.key) {
                    i++;
                }
            }
            C[i].insertNonFull(e);
        }
    }

    public void splitChild(int i, BTreeNode y) {
        BTreeNode z = new BTreeNode(y.t, y.leaf);
        z.n = t - 1;

        for (int j = 0; j < t - 1; j++) {
            z.entries[j] = y.entries[j + t];
        }
        if (!y.leaf) {
            for (int j = 0; j < t; j++) {
                z.C[j] = y.C[j + t];
            }
        }
        y.n = t - 1;

        for (int j = n; j >= i + 1; j--) {
            C[j + 1] = C[j];
        }
        C[i + 1] = z;

        for (int j = n - 1; j >= i; j--) {
            entries[j + 1] = entries[j];
        }
        entries[i] = y.entries[t - 1];
        n = n + 1;
    }
}
