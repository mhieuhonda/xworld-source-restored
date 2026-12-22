package io.adjoe.joshi;

import io.adjoe.joshi.LinkedHashTreeMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0086\u0002J\u001c\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/adjoe/joshi/AvlIterator;", "K", o5.a.GPS_MEASUREMENT_INTERRUPTED, "", "()V", "stackTop", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "next", "reset", "", "root", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AvlIterator<K, V> {
    private LinkedHashTreeMap.Node<K, V> stackTop;

    public final LinkedHashTreeMap.Node<K, V> next() {
        LinkedHashTreeMap.Node<K, V> node = this.stackTop;
        if (node == null) {
            return null;
        }
        LinkedHashTreeMap.Node<K, V> node2 = node.parent;
        node.parent = null;
        LinkedHashTreeMap.Node<K, V> node3 = node.right;
        while (true) {
            LinkedHashTreeMap.Node<K, V> node4 = node2;
            node2 = node3;
            if (node2 == null) {
                this.stackTop = node4;
                return node;
            }
            node2.parent = node4;
            node3 = node2.left;
        }
    }

    public final void reset(LinkedHashTreeMap.Node<K, V> root) {
        LinkedHashTreeMap.Node<K, V> node = null;
        while (root != null) {
            root.parent = node;
            node = root;
            root = root.left;
        }
        this.stackTop = node;
    }
}
