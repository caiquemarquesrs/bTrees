import java.io.IOException;

public class ProductManager {
    private DatabaseFile databaseFile;
    private BTree btree;

    public ProductManager(String dbFilename, int btreeDegree) throws IOException {
        this.databaseFile = new DatabaseFile(dbFilename);
        this.btree = new BTree(btreeDegree);
    }

    public void createProduct(int id, String nome, double preco) throws IOException {
        Produto p = new Produto(id, nome, preco);
        long address = databaseFile.write(p);
        IndexEntry entry = new IndexEntry(id, address);
        btree.insert(entry);
    }

    public Produto findProductById(int id) throws IOException {
        IndexEntry entry = btree.search(id);
        if (entry == null) return null;
        return databaseFile.read(entry.address);
    }

    public void printIndex() {
        btree.traverse();
        System.out.println();
    }
}
