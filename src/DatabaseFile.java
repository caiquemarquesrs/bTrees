import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class DatabaseFile {
    private final File file;
    private final int recordSize;

    public DatabaseFile(String filename) throws IOException {
        this.file = new File(filename);
        this.recordSize = Produto.RECORD_SIZE;
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public synchronized long write(Produto p) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            long pos = raf.length();
            raf.seek(pos);
            raf.write(p.toBytes());
            return pos;
        }
    }

    public synchronized Produto read(long position) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            if (position < 0 || position + recordSize > raf.length()) {
                throw new IOException("Invalid read position");
            }
            raf.seek(position);
            byte[] data = new byte[recordSize];
            raf.readFully(data);
            return Produto.fromBytes(data);
        }
    }
}
