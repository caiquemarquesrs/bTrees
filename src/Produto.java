import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class Produto {
    public static final int RECORD_SIZE = 100; // bytes
    private int id;
    private String nome;
    private double preco;

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    public byte[] toBytes() {
        ByteBuffer buffer = ByteBuffer.allocate(RECORD_SIZE);
        buffer.putInt(id);

        byte[] nameBytes = nome == null ? new byte[0] : nome.getBytes(StandardCharsets.UTF_8);
        if (nameBytes.length > 88) {
            buffer.put(nameBytes, 0, 88);
        } else {
            buffer.put(nameBytes);
            int remaining = 88 - nameBytes.length;
            byte[] pad = new byte[remaining];
            Arrays.fill(pad, (byte) ' ');
            buffer.put(pad);
        }

        buffer.putDouble(preco);
        return buffer.array();
    }

    public static Produto fromBytes(byte[] data) {
        if (data == null || data.length < RECORD_SIZE) {
            throw new IllegalArgumentException("Invalid record size");
        }
        ByteBuffer buffer = ByteBuffer.wrap(data);
        int id = buffer.getInt();
        byte[] nameBytes = new byte[88];
        buffer.get(nameBytes);
        String nome = new String(nameBytes, StandardCharsets.UTF_8).trim();
        double preco = buffer.getDouble();
        return new Produto(id, nome, preco);
    }

    @Override
    public String toString() {
        return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco + "}";
    }
}