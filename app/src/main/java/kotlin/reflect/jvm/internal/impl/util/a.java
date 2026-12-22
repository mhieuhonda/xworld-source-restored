package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0462a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final kotlin.reflect.d f32327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32328b;

        public AbstractC0462a(@NotNull kotlin.reflect.d key, int i10) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f32327a = key;
            this.f32328b = i10;
        }

        public final Object extractValue(@NotNull a thisRef) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            return thisRef.getArrayMap().get(this.f32328b);
        }
    }

    @NotNull
    public abstract c getArrayMap();

    @NotNull
    public abstract TypeRegistry getTypeRegistry();

    public final boolean isEmpty() {
        return getArrayMap().getSize() == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<Object> iterator() {
        return getArrayMap().iterator();
    }

    public abstract void registerComponent(@NotNull kotlin.reflect.d dVar, @NotNull Object obj);
}
