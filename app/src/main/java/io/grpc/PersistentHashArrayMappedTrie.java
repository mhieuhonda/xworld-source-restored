package io.grpc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class PersistentHashArrayMappedTrie<K, V> {
    private final Node<K, V> root;

    public static final class CollisionLeaf<K, V> implements Node<K, V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final K[] keys;
        private final V[] values;

        public CollisionLeaf(K k10, V v10, K k11, V v11) {
            this(new Object[]{k10, k11}, new Object[]{v10, v11});
        }

        private int indexOfKey(K k10) {
            int i10 = 0;
            while (true) {
                K[] kArr = this.keys;
                if (i10 >= kArr.length) {
                    return -1;
                }
                if (kArr[i10] == k10) {
                    return i10;
                }
                i10++;
            }
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k10, int i10, int i11) {
            int i12 = 0;
            while (true) {
                K[] kArr = this.keys;
                if (i12 >= kArr.length) {
                    return null;
                }
                if (kArr[i12] == k10) {
                    return this.values[i12];
                }
                i12++;
            }
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k10, V v10, int i10, int i11) {
            int iHashCode = this.keys[0].hashCode();
            if (iHashCode != i10) {
                return CompressedIndex.combine(new Leaf(k10, v10), i10, this, iHashCode, i11);
            }
            int iIndexOfKey = indexOfKey(k10);
            if (iIndexOfKey != -1) {
                K[] kArr = this.keys;
                Object[] objArrCopyOf = Arrays.copyOf(kArr, kArr.length);
                Object[] objArrCopyOf2 = Arrays.copyOf(this.values, this.keys.length);
                objArrCopyOf[iIndexOfKey] = k10;
                objArrCopyOf2[iIndexOfKey] = v10;
                return new CollisionLeaf(objArrCopyOf, objArrCopyOf2);
            }
            K[] kArr2 = this.keys;
            Object[] objArrCopyOf3 = Arrays.copyOf(kArr2, kArr2.length + 1);
            Object[] objArrCopyOf4 = Arrays.copyOf(this.values, this.keys.length + 1);
            K[] kArr3 = this.keys;
            objArrCopyOf3[kArr3.length] = k10;
            objArrCopyOf4[kArr3.length] = v10;
            return new CollisionLeaf(objArrCopyOf3, objArrCopyOf4);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return this.values.length;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CollisionLeaf(");
            for (int i10 = 0; i10 < this.values.length; i10++) {
                sb2.append("(key=");
                sb2.append(this.keys[i10]);
                sb2.append(" value=");
                sb2.append(this.values[i10]);
                sb2.append(") ");
            }
            sb2.append(")");
            return sb2.toString();
        }

        private CollisionLeaf(K[] kArr, V[] vArr) {
            this.keys = kArr;
            this.values = vArr;
        }
    }

    public static final class CompressedIndex<K, V> implements Node<K, V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int BITS = 5;
        private static final int BITS_MASK = 31;
        final int bitmap;
        private final int size;
        final Node<K, V>[] values;

        private CompressedIndex(int i10, Node<K, V>[] nodeArr, int i11) {
            this.bitmap = i10;
            this.values = nodeArr;
            this.size = i11;
        }

        public static <K, V> Node<K, V> combine(Node<K, V> node, int i10, Node<K, V> node2, int i11, int i12) {
            int iIndexBit = indexBit(i10, i12);
            int iIndexBit2 = indexBit(i11, i12);
            if (iIndexBit == iIndexBit2) {
                Node nodeCombine = combine(node, i10, node2, i11, i12 + 5);
                return new CompressedIndex(iIndexBit, new Node[]{nodeCombine}, nodeCombine.size());
            }
            if (uncompressedIndex(i10, i12) > uncompressedIndex(i11, i12)) {
                node2 = node;
                node = node2;
            }
            return new CompressedIndex(iIndexBit | iIndexBit2, new Node[]{node, node2}, node.size() + node2.size());
        }

        private int compressedIndex(int i10) {
            return Integer.bitCount((i10 - 1) & this.bitmap);
        }

        private static int indexBit(int i10, int i11) {
            return 1 << uncompressedIndex(i10, i11);
        }

        private static int uncompressedIndex(int i10, int i11) {
            return (i10 >>> i11) & 31;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k10, int i10, int i11) {
            int iIndexBit = indexBit(i10, i11);
            if ((this.bitmap & iIndexBit) == 0) {
                return null;
            }
            return this.values[compressedIndex(iIndexBit)].get(k10, i10, i11 + 5);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k10, V v10, int i10, int i11) {
            int iIndexBit = indexBit(i10, i11);
            int iCompressedIndex = compressedIndex(iIndexBit);
            int i12 = this.bitmap;
            if ((i12 & iIndexBit) != 0) {
                Node<K, V>[] nodeArr = this.values;
                Node[] nodeArr2 = (Node[]) Arrays.copyOf(nodeArr, nodeArr.length);
                nodeArr2[iCompressedIndex] = this.values[iCompressedIndex].put(k10, v10, i10, i11 + 5);
                return new CompressedIndex(this.bitmap, nodeArr2, (size() + nodeArr2[iCompressedIndex].size()) - this.values[iCompressedIndex].size());
            }
            int i13 = i12 | iIndexBit;
            Node<K, V>[] nodeArr3 = this.values;
            Node[] nodeArr4 = new Node[nodeArr3.length + 1];
            System.arraycopy(nodeArr3, 0, nodeArr4, 0, iCompressedIndex);
            nodeArr4[iCompressedIndex] = new Leaf(k10, v10);
            Node<K, V>[] nodeArr5 = this.values;
            System.arraycopy(nodeArr5, iCompressedIndex, nodeArr4, iCompressedIndex + 1, nodeArr5.length - iCompressedIndex);
            return new CompressedIndex(i13, nodeArr4, size() + 1);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return this.size;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CompressedIndex(");
            sb2.append(String.format("bitmap=%s ", Integer.toBinaryString(this.bitmap)));
            for (Node<K, V> node : this.values) {
                sb2.append(node);
                sb2.append(" ");
            }
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class Leaf<K, V> implements Node<K, V> {
        private final K key;
        private final V value;

        public Leaf(K k10, V v10) {
            this.key = k10;
            this.value = v10;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k10, int i10, int i11) {
            if (this.key == k10) {
                return this.value;
            }
            return null;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k10, V v10, int i10, int i11) {
            int iHashCode = this.key.hashCode();
            return iHashCode != i10 ? CompressedIndex.combine(new Leaf(k10, v10), i10, this, iHashCode, i11) : this.key == k10 ? new Leaf(k10, v10) : new CollisionLeaf(this.key, this.value, k10, v10);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return 1;
        }

        public String toString() {
            return String.format("Leaf(key=%s value=%s)", this.key, this.value);
        }
    }

    public interface Node<K, V> {
        V get(K k10, int i10, int i11);

        Node<K, V> put(K k10, V v10, int i10, int i11);

        int size();
    }

    public PersistentHashArrayMappedTrie() {
        this(null);
    }

    public V get(K k10) {
        Node<K, V> node = this.root;
        if (node == null) {
            return null;
        }
        return node.get(k10, k10.hashCode(), 0);
    }

    public PersistentHashArrayMappedTrie<K, V> put(K k10, V v10) {
        Node<K, V> node = this.root;
        return node == null ? new PersistentHashArrayMappedTrie<>(new Leaf(k10, v10)) : new PersistentHashArrayMappedTrie<>(node.put(k10, v10, k10.hashCode(), 0));
    }

    public int size() {
        Node<K, V> node = this.root;
        if (node == null) {
            return 0;
        }
        return node.size();
    }

    private PersistentHashArrayMappedTrie(Node<K, V> node) {
        this.root = node;
    }
}
