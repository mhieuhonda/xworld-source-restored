package androidx.compose.runtime.snapshots;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends y implements Iterator, KMutableIterator {
    public a0(@NotNull t tVar, @NotNull Iterator<? extends Map.Entry<Object, Object>> it) {
        super(tVar, it);
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry<Object, Object> next = getNext();
        if (next == null) {
            throw new IllegalStateException();
        }
        advance();
        return next.getValue();
    }
}
