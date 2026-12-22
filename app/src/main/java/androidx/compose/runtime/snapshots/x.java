package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class x extends y implements Iterator, KMutableIterator {

    public static final class a implements Map.Entry, KMutableMap.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f8317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f8318b;

        public a() {
            Map.Entry<Object, Object> current = x.this.getCurrent();
            Intrinsics.checkNotNull(current);
            this.f8317a = current.getKey();
            Map.Entry<Object, Object> current2 = x.this.getCurrent();
            Intrinsics.checkNotNull(current2);
            this.f8318b = current2.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f8317a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f8318b;
        }

        @Override // java.util.Map.Entry
        public void setValue(Object obj) {
            this.f8318b = obj;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            x xVar = x.this;
            if (xVar.getMap().getModification$runtime_release() != xVar.f8322c) {
                throw new ConcurrentModificationException();
            }
            Object value = getValue();
            xVar.getMap().put(getKey(), obj);
            setValue(obj);
            return value;
        }
    }

    public x(@NotNull t tVar, @NotNull Iterator<? extends Map.Entry<Object, Object>> it) {
        super(tVar, it);
    }

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<Object, Object> next() {
        advance();
        if (getCurrent() != null) {
            return new a();
        }
        throw new IllegalStateException();
    }
}
