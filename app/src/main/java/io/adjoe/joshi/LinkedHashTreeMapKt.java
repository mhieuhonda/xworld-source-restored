package io.adjoe.joshi;

import io.adjoe.joshi.LinkedHashTreeMap;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u0005\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0018\u00010\u00070\u0006\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t2\u001a\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t\u0018\u00010\u00070\u0006H\u0000¢\u0006\u0002\u0010\u000b\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0003\u0010\u0004¨\u0006\f"}, d2 = {"NATURAL_ORDER", "Ljava/util/Comparator;", "", "getNATURAL_ORDER$annotations", "()V", "doubleCapacity", "", "Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "K", o5.a.GPS_MEASUREMENT_INTERRUPTED, "oldTable", "([Lio/adjoe/joshi/LinkedHashTreeMap$Node;)[Lio/adjoe/joshi/LinkedHashTreeMap$Node;", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkedHashTreeMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkedHashTreeMap.kt\nio/adjoe/joshi/LinkedHashTreeMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nio/adjoe/joshi/internal/Util\n*L\n1#1,787:1\n1#2:788\n484#3:789\n477#3,9:790\n484#3:799\n477#3,9:800\n484#3:809\n477#3,9:810\n484#3:819\n477#3,9:820\n*S KotlinDebug\n*F\n+ 1 LinkedHashTreeMap.kt\nio/adjoe/joshi/LinkedHashTreeMapKt\n*L\n613#1:789\n613#1:790,9\n627#1:799\n627#1:800,9\n628#1:809\n628#1:810,9\n630#1:819\n630#1:820,9\n*E\n"})
public final class LinkedHashTreeMapKt {

    @NotNull
    private static final Comparator<Object> NATURAL_ORDER = new Comparator() { // from class: io.adjoe.joshi.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LinkedHashTreeMapKt.NATURAL_ORDER$lambda$0(obj, obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NATURAL_ORDER$lambda$0(Object obj, Object obj2) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Comparable<kotlin.Any>");
        Intrinsics.checkNotNull(obj2);
        return ((Comparable) obj).compareTo(obj2);
    }

    @NotNull
    public static final <K, V> LinkedHashTreeMap.Node<K, V>[] doubleCapacity(@NotNull LinkedHashTreeMap.Node<K, V>[] oldTable) {
        Intrinsics.checkNotNullParameter(oldTable, "oldTable");
        int length = oldTable.length;
        LinkedHashTreeMap.Node<K, V>[] nodeArr = new LinkedHashTreeMap.Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            LinkedHashTreeMap.Node<K, V> node = oldTable[i10];
            if (node != null) {
                avlIterator.reset(node);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    LinkedHashTreeMap.Node<K, V> next = avlIterator.next();
                    if (next == null) {
                        break;
                    }
                    if ((next.hash & length) == 0) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                avlBuilder.reset(i11);
                avlBuilder2.reset(i12);
                avlIterator.reset(node);
                while (true) {
                    LinkedHashTreeMap.Node<K, V> next2 = avlIterator.next();
                    if (next2 == null) {
                        break;
                    }
                    if ((next2.hash & length) == 0) {
                        avlBuilder.add(next2);
                    } else {
                        avlBuilder2.add(next2);
                    }
                }
                nodeArr[i10] = i11 > 0 ? avlBuilder.root() : null;
                nodeArr[i10 + length] = i12 > 0 ? avlBuilder2.root() : null;
            }
        }
        return nodeArr;
    }

    private static /* synthetic */ void getNATURAL_ORDER$annotations() {
    }
}
