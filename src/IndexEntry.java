public class IndexEntry implements Comparable<IndexEntry> {
    public int key;
    public long address;

    public IndexEntry(int key, long address) {
        this.key = key;
        this.address = address;
    }

    @Override
    public int compareTo(IndexEntry other) {
        return Integer.compare(this.key, other.key);
    }

    @Override
    public String toString() {
        return "IndexEntry{key=" + key + ", address=" + address + "}";
    }
}