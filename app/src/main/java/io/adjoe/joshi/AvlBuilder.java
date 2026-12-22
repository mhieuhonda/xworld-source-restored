package io.adjoe.joshi;

import io.adjoe.joshi.LinkedHashTreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nJ\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/adjoe/joshi/AvlBuilder;", "K", o5.a.GPS_MEASUREMENT_INTERRUPTED, "", "()V", "leavesSkipped", "", "leavesToSkip", "size", "stack", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "add", "", "node", "reset", "targetSize", "root", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AvlBuilder<K, V> {
    private int leavesSkipped;
    private int leavesToSkip;
    private int size;
    private LinkedHashTreeMap.Node<K, V> stack;

    public final void add(@NotNull LinkedHashTreeMap.Node<K, V> node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.right = null;
        node.parent = null;
        node.left = null;
        node.height = 1;
        int i10 = this.leavesToSkip;
        if (i10 > 0) {
            int i11 = this.size;
            if ((i11 & 1) == 0) {
                this.size = i11 + 1;
                this.leavesToSkip = i10 - 1;
                this.leavesSkipped++;
            }
        }
        node.parent = this.stack;
        this.stack = node;
        int i12 = this.size;
        int i13 = i12 + 1;
        this.size = i13;
        int i14 = this.leavesToSkip;
        if (i14 > 0 && (i13 & 1) == 0) {
            this.size = i12 + 2;
            this.leavesToSkip = i14 - 1;
            this.leavesSkipped++;
        }
        int i15 = 4;
        while (true) {
            int i16 = i15 - 1;
            if ((this.size & i16) != i16) {
                return;
            }
            int i17 = this.leavesSkipped;
            if (i17 == 0) {
                LinkedHashTreeMap.Node<K, V> node2 = this.stack;
                Intrinsics.checkNotNull(node2);
                LinkedHashTreeMap.Node<K, V> node3 = node2.parent;
                Intrinsics.checkNotNull(node3);
                LinkedHashTreeMap.Node<K, V> node4 = node3.parent;
                Intrinsics.checkNotNull(node4);
                node3.parent = node4.parent;
                this.stack = node3;
                node3.left = node4;
                node3.right = node2;
                node3.height = node2.height + 1;
                node4.parent = node3;
                node2.parent = node3;
            } else if (i17 == 1) {
                LinkedHashTreeMap.Node<K, V> node5 = this.stack;
                Intrinsics.checkNotNull(node5);
                LinkedHashTreeMap.Node<K, V> node6 = node5.parent;
                Intrinsics.checkNotNull(node6);
                this.stack = node6;
                node6.right = node5;
                node6.height = node5.height + 1;
                node5.parent = node6;
                this.leavesSkipped = 0;
            } else if (i17 == 2) {
                this.leavesSkipped = 0;
            }
            i15 *= 2;
        }
    }

    public final void reset(int targetSize) {
        this.leavesToSkip = ((Integer.highestOneBit(targetSize) * 2) - 1) - targetSize;
        this.size = 0;
        this.leavesSkipped = 0;
        this.stack = null;
    }

    @NotNull
    public final LinkedHashTreeMap.Node<K, V> root() {
        LinkedHashTreeMap.Node<K, V> node = this.stack;
        Intrinsics.checkNotNull(node);
        if (node.parent == null) {
            return node;
        }
        throw new IllegalStateException("Check failed.");
    }
}
