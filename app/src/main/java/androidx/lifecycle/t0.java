package androidx.lifecycle;

import android.os.Bundle;
import d6.f;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r5.b f14254b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t0 createHandle(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new t0();
            }
            ClassLoader classLoader = t0.class.getClassLoader();
            Intrinsics.checkNotNull(classLoader);
            bundle.setClassLoader(classLoader);
            return new t0(d6.b.m4775toMapimpl(d6.b.m4694constructorimpl(bundle)));
        }

        public final boolean validateValue(Object obj) {
            return r5.c.isAcceptableType(obj);
        }

        public a() {
        }
    }

    public t0(@NotNull Map<String, ? extends Object> initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.f14253a = new LinkedHashMap();
        this.f14254b = new r5.b(initialState);
    }

    @NotNull
    public static final t0 createHandle(Bundle bundle, Bundle bundle2) {
        return Companion.createHandle(bundle, bundle2);
    }

    public final k0 a(String str, boolean z10, Object obj) {
        b bVar;
        if (this.f14254b.getMutableFlows().containsKey(str)) {
            throw new IllegalArgumentException(x0.a(str).toString());
        }
        Map map = this.f14253a;
        Object obj2 = map.get(str);
        if (obj2 == null) {
            if (this.f14254b.getRegular().containsKey(str)) {
                bVar = new b(this, str, this.f14254b.getRegular().get(str));
            } else if (z10) {
                this.f14254b.getRegular().put(str, obj);
                bVar = new b(this, str, obj);
            } else {
                bVar = new b(this, str);
            }
            obj2 = bVar;
            map.put(str, obj2);
        }
        return (b) obj2;
    }

    public final void clearSavedStateProvider(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f14254b.clearSavedStateProvider(key);
    }

    public final boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f14254b.contains(key);
    }

    public final <T> T get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f14254b.get(key);
    }

    @NotNull
    public final <T> k0 getLiveData(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        k0 k0VarA = a(key, false, null);
        Intrinsics.checkNotNull(k0VarA, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return k0VarA;
    }

    @NotNull
    public final <T> MutableStateFlow<T> getMutableStateFlow(@NotNull String key, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f14253a.containsKey(key)) {
            throw new IllegalArgumentException(x0.a(key).toString());
        }
        return this.f14254b.getMutableStateFlow(key, t10);
    }

    @NotNull
    public final <T> StateFlow<T> getStateFlow(@NotNull String key, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f14254b.getMutableFlows().containsKey(key) ? FlowKt.asStateFlow(this.f14254b.getMutableStateFlow(key, t10)) : this.f14254b.getStateFlow(key, t10);
    }

    @NotNull
    public final Set<String> keys() {
        return kotlin.collections.n1.plus((Set) this.f14254b.keys(), (Iterable) this.f14253a.keySet());
    }

    public final <T> T remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t10 = (T) this.f14254b.remove(key);
        b bVar = (b) this.f14253a.remove(key);
        if (bVar != null) {
            bVar.detach();
        }
        return t10;
    }

    @NotNull
    public final f.b savedStateProvider() {
        return this.f14254b.getSavedStateProvider();
    }

    public final <T> void set(@NotNull String key, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Companion.validateValue(t10)) {
            Object obj = this.f14253a.get(key);
            k0 k0Var = obj instanceof k0 ? (k0) obj : null;
            if (k0Var != null) {
                k0Var.setValue(t10);
            }
            this.f14254b.set(key, t10);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't put value with type ");
        Intrinsics.checkNotNull(t10);
        sb2.append(t10.getClass());
        sb2.append(" into saved state");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final void setSavedStateProvider(@NotNull String key, @NotNull f.b provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f14254b.setSavedStateProvider(key, provider);
    }

    @NotNull
    public final <T> k0 getLiveData(@NotNull String key, T t10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return a(key, true, t10);
    }

    public static final class b extends k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f14255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public t0 f14256b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t0 t0Var, @NotNull String key, Object obj) {
            super(obj);
            Intrinsics.checkNotNullParameter(key, "key");
            this.f14255a = key;
            this.f14256b = t0Var;
        }

        public final void detach() {
            this.f14256b = null;
        }

        @Override // androidx.lifecycle.k0, androidx.lifecycle.g0
        public void setValue(Object obj) {
            r5.b bVar;
            t0 t0Var = this.f14256b;
            if (t0Var != null && (bVar = t0Var.f14254b) != null) {
                bVar.set(this.f14255a, obj);
            }
            super.setValue(obj);
        }

        public b(t0 t0Var, @NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f14255a = key;
            this.f14256b = t0Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t0() {
        this.f14253a = new LinkedHashMap();
        this.f14254b = new r5.b(null, 1, 0 == true ? 1 : 0);
    }
}
