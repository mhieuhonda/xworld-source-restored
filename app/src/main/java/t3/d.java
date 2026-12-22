package t3;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s3.j;
import t3.t;

/* JADX INFO: loaded from: classes.dex */
public class d extends kotlin.collections.f implements s3.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f45872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f45873d;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f45871e = new d(t.Companion.getEMPTY$runtime_release(), 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <K, V> d emptyOf$runtime_release() {
            d dVar = d.f45871e;
            Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return dVar;
        }

        public a() {
        }
    }

    public d(@NotNull t tVar, int i10) {
        this.f45872c = tVar;
        this.f45873d = i10;
    }

    @Override // java.util.Map, s3.j
    @NotNull
    public s3.j clear() {
        return Companion.emptyOf$runtime_release();
    }

    @Override // kotlin.collections.f, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f45872c.containsKey(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ s3.f entrySet() {
        return getEntries();
    }

    public final s3.f f() {
        return new n(this);
    }

    @Override // kotlin.collections.f, java.util.Map
    public Object get(Object obj) {
        return this.f45872c.get(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // kotlin.collections.f, s3.j, s3.e, androidx.compose.runtime.x1
    @NotNull
    public s3.f getEntries() {
        return f();
    }

    @NotNull
    public final t getNode$runtime_release() {
        return this.f45872c;
    }

    @Override // kotlin.collections.f
    public int getSize() {
        return this.f45873d;
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ s3.f keySet() {
        return getKeys();
    }

    @Override // java.util.Map, s3.j
    @NotNull
    public s3.j putAll(@NotNull Map<Object, Object> map) {
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        j.a aVarBuilder = builder();
        aVarBuilder.putAll(map);
        return aVarBuilder.build();
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ s3.b values() {
        return getValues();
    }

    @Override // s3.j, androidx.compose.runtime.x1
    @NotNull
    public f builder() {
        return new f(this);
    }

    @Override // kotlin.collections.f, s3.j, s3.e, androidx.compose.runtime.x1
    @NotNull
    public final Set<Map.Entry<Object, Object>> getEntries() {
        return f();
    }

    @Override // kotlin.collections.f
    @NotNull
    public s3.f getKeys() {
        return new p(this);
    }

    @Override // kotlin.collections.f
    @NotNull
    public s3.b getValues() {
        return new r(this);
    }

    @Override // kotlin.collections.f, java.util.Map
    @NotNull
    public d put(Object obj, Object obj2) {
        t.b bVarPut = this.f45872c.put(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return bVarPut == null ? this : new d(bVarPut.getNode(), size() + bVarPut.getSizeDelta());
    }

    @Override // kotlin.collections.f, java.util.Map
    @NotNull
    public d remove(Object obj) {
        t tVarRemove = this.f45872c.remove(obj != null ? obj.hashCode() : 0, obj, 0);
        if (this.f45872c == tVarRemove) {
            return this;
        }
        if (tVarRemove == null) {
            return Companion.emptyOf$runtime_release();
        }
        return new d(tVarRemove, size() - 1);
    }

    @Override // java.util.Map, s3.j
    @NotNull
    public d remove(Object obj, Object obj2) {
        t tVarRemove = this.f45872c.remove(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        if (this.f45872c == tVarRemove) {
            return this;
        }
        if (tVarRemove == null) {
            return Companion.emptyOf$runtime_release();
        }
        return new d(tVarRemove, size() - 1);
    }
}
