package androidx.compose.runtime.internal;

import androidx.compose.runtime.s;
import androidx.compose.runtime.w;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.w3;
import androidx.compose.runtime.x1;
import j$.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t3.t;

/* JADX INFO: loaded from: classes.dex */
public final class e extends t3.d implements x1, Map {
    public static final int $stable = 0;

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f8083f;

    public static final class a extends t3.f implements x1.a, Map {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public e f8084g;

        public a(@NotNull e eVar) {
            super(eVar);
            this.f8084g = eVar;
        }

        public /* bridge */ boolean containsKey(s sVar) {
            return super.containsKey((Object) sVar);
        }

        public /* bridge */ boolean containsValue(w3 w3Var) {
            return super.containsValue((Object) w3Var);
        }

        public /* bridge */ w3 get(s sVar) {
            return (w3) super.get((Object) sVar);
        }

        @NotNull
        public final e getMap$runtime_release() {
            return this.f8084g;
        }

        public /* bridge */ w3 getOrDefault(s sVar, w3 w3Var) {
            return (w3) Map.CC.$default$getOrDefault(this, sVar, w3Var);
        }

        public /* bridge */ w3 remove(s sVar) {
            return (w3) super.remove((Object) sVar);
        }

        public final void setMap$runtime_release(@NotNull e eVar) {
            this.f8084g = eVar;
        }

        @Override // t3.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof s) {
                return containsKey((s) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof w3) {
                return containsValue((w3) obj);
            }
            return false;
        }

        @Override // t3.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ w3 get(Object obj) {
            if (obj instanceof s) {
                return get((s) obj);
            }
            return null;
        }

        public final /* bridge */ w3 getOrDefault(Object obj, w3 w3Var) {
            return !(obj instanceof s) ? w3Var : getOrDefault((s) obj, w3Var);
        }

        @Override // t3.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ w3 remove(Object obj) {
            if (obj instanceof s) {
                return remove((s) obj);
            }
            return null;
        }

        @Override // t3.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof s) {
                return get((s) obj);
            }
            return null;
        }

        @Override // t3.f, java.util.Map, j$.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof s) ? obj2 : getOrDefault((s) obj, (w3) obj2);
        }

        @Override // t3.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof s) {
                return remove((s) obj);
            }
            return null;
        }

        @Override // t3.f, s3.j.a, androidx.compose.runtime.x1.a
        @NotNull
        public e build() {
            e eVar;
            if (getNode$runtime_release() == this.f8084g.getNode$runtime_release()) {
                eVar = this.f8084g;
            } else {
                setOwnership(new x3.e());
                eVar = new e(getNode$runtime_release(), size());
            }
            this.f8084g = eVar;
            return eVar;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getEmpty$annotations() {
        }

        @NotNull
        public final e getEmpty() {
            return e.f8083f;
        }

        public b() {
        }
    }

    static {
        t eMPTY$runtime_release = t.Companion.getEMPTY$runtime_release();
        Intrinsics.checkNotNull(eMPTY$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f8083f = new e(eMPTY$runtime_release, 0);
    }

    public e(@NotNull t tVar, int i10) {
        super(tVar, i10);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    public /* bridge */ boolean containsKey(s sVar) {
        return super.containsKey((Object) sVar);
    }

    public /* bridge */ boolean containsValue(w3 w3Var) {
        return super.containsValue((Object) w3Var);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // androidx.compose.runtime.x1, androidx.compose.runtime.v
    public /* bridge */ w3 get(s sVar) {
        return (w3) super.get((Object) sVar);
    }

    @Override // androidx.compose.runtime.x1, androidx.compose.runtime.t
    public /* bridge */ /* synthetic */ Object getCurrentValue(@NotNull s sVar) {
        return w1.a(this, sVar);
    }

    @Override // t3.d, kotlin.collections.f, s3.j, s3.e, androidx.compose.runtime.x1
    @NotNull
    public s3.f getEntries() {
        return super.getEntries();
    }

    public /* bridge */ w3 getOrDefault(s sVar, w3 w3Var) {
        return (w3) Map.CC.$default$getOrDefault(this, sVar, w3Var);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // androidx.compose.runtime.x1
    @NotNull
    public x1 putValue(@NotNull s sVar, @NotNull w3 w3Var) {
        t.b bVarPut = getNode$runtime_release().put(sVar.hashCode(), sVar, w3Var, 0);
        return bVarPut == null ? this : new e(bVarPut.getNode(), size() + bVarPut.getSizeDelta());
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ boolean remove(Object obj, Object obj2) {
        return Map.CC.$default$remove(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ Object replace(Object obj, Object obj2) {
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // t3.d, kotlin.collections.f, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof s) {
            return containsKey((s) obj);
        }
        return false;
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof w3) {
            return containsValue((w3) obj);
        }
        return false;
    }

    @Override // t3.d, kotlin.collections.f, java.util.Map
    public final /* bridge */ w3 get(Object obj) {
        if (obj instanceof s) {
            return get((s) obj);
        }
        return null;
    }

    public final /* bridge */ w3 getOrDefault(Object obj, w3 w3Var) {
        return !(obj instanceof s) ? w3Var : getOrDefault((s) obj, w3Var);
    }

    @Override // java.util.Map, j$.util.Map
    public /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // t3.d, kotlin.collections.f, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof s) {
            return get((s) obj);
        }
        return null;
    }

    @Override // java.util.Map, j$.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof s) ? obj2 : getOrDefault((s) obj, (w3) obj2);
    }

    @Override // t3.d, s3.j, androidx.compose.runtime.x1
    @NotNull
    public a builder() {
        return new a(this);
    }

    @Override // androidx.compose.runtime.x1, androidx.compose.runtime.v
    public <T> T get(@NotNull s sVar) {
        return (T) w.read(this, sVar);
    }
}
