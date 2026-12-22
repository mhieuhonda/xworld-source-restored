package v3;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s3.j;

/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.collections.f implements s3.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f47006f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f47007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f47008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t3.d f47009e;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <K, V> c emptyOf$runtime_release() {
            c cVar = c.f47006f;
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
            return cVar;
        }

        public a() {
        }
    }

    static {
        x3.c cVar = x3.c.INSTANCE;
        f47006f = new c(cVar, cVar, t3.d.Companion.emptyOf$runtime_release());
    }

    public c(Object obj, Object obj2, @NotNull t3.d dVar) {
        this.f47007c = obj;
        this.f47008d = obj2;
        this.f47009e = dVar;
    }

    private final s3.f f() {
        return new l(this);
    }

    @Override // s3.j, androidx.compose.runtime.x1
    @NotNull
    public j.a builder() {
        return new d(this);
    }

    @Override // java.util.Map, s3.j
    @NotNull
    public s3.j clear() {
        return Companion.emptyOf$runtime_release();
    }

    @Override // kotlin.collections.f, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f47009e.containsKey(obj);
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ s3.f entrySet() {
        return getEntries();
    }

    @Override // kotlin.collections.f, java.util.Map
    public Object get(Object obj) {
        v3.a aVar = (v3.a) this.f47009e.get(obj);
        if (aVar != null) {
            return aVar.getValue();
        }
        return null;
    }

    @Override // kotlin.collections.f, s3.j, s3.e, androidx.compose.runtime.x1
    @NotNull
    public s3.f getEntries() {
        return f();
    }

    public final Object getFirstKey$runtime_release() {
        return this.f47007c;
    }

    @NotNull
    public final t3.d getHashMap$runtime_release() {
        return this.f47009e;
    }

    public final Object getLastKey$runtime_release() {
        return this.f47008d;
    }

    @Override // kotlin.collections.f
    public int getSize() {
        return this.f47009e.size();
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

    @Override // kotlin.collections.f, s3.j, s3.e, androidx.compose.runtime.x1
    @NotNull
    public final Set<Map.Entry<Object, Object>> getEntries() {
        return f();
    }

    @Override // kotlin.collections.f
    @NotNull
    public s3.f getKeys() {
        return new n(this);
    }

    @Override // kotlin.collections.f
    @NotNull
    public s3.b getValues() {
        return new q(this);
    }

    @Override // kotlin.collections.f, java.util.Map
    @NotNull
    public c put(Object obj, Object obj2) {
        if (isEmpty()) {
            return new c(obj, obj, this.f47009e.put(obj, (Object) new v3.a(obj2)));
        }
        v3.a aVar = (v3.a) this.f47009e.get(obj);
        if (aVar != null) {
            if (aVar.getValue() == obj2) {
                return this;
            }
            return new c(this.f47007c, this.f47008d, this.f47009e.put(obj, (Object) aVar.withValue(obj2)));
        }
        Object obj3 = this.f47008d;
        Object obj4 = this.f47009e.get(obj3);
        Intrinsics.checkNotNull(obj4);
        return new c(this.f47007c, obj, this.f47009e.put(obj3, (Object) ((v3.a) obj4).withNext(obj)).put(obj, (Object) new v3.a(obj2, obj3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.f, java.util.Map
    @NotNull
    public c remove(Object obj) {
        v3.a aVar = (v3.a) this.f47009e.get(obj);
        if (aVar == null) {
            return this;
        }
        t3.d dVarRemove = this.f47009e.remove(obj);
        if (aVar.getHasPrevious()) {
            V v10 = dVarRemove.get(aVar.getPrevious());
            Intrinsics.checkNotNull(v10);
            dVarRemove = dVarRemove.put(aVar.getPrevious(), (Object) ((v3.a) v10).withNext(aVar.getNext()));
        }
        if (aVar.getHasNext()) {
            V v11 = dVarRemove.get(aVar.getNext());
            Intrinsics.checkNotNull(v11);
            dVarRemove = dVarRemove.put(aVar.getNext(), (Object) ((v3.a) v11).withPrevious(aVar.getPrevious()));
        }
        return new c(!aVar.getHasPrevious() ? aVar.getNext() : this.f47007c, !aVar.getHasNext() ? aVar.getPrevious() : this.f47008d, dVarRemove);
    }

    @Override // java.util.Map, s3.j
    @NotNull
    public c remove(Object obj, Object obj2) {
        v3.a aVar = (v3.a) this.f47009e.get(obj);
        return (aVar != null && Intrinsics.areEqual(aVar.getValue(), obj2)) ? remove(obj) : this;
    }
}
