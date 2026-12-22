package e6;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.w;
import d6.f;
import d6.i;
import d6.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.c1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f24325i = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f24327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f24328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f24329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f24331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24333h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public c(@NotNull i owner, @NotNull Function0<Unit> onAttach) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onAttach, "onAttach");
        this.f24326a = owner;
        this.f24327b = onAttach;
        this.f24328c = new d();
        this.f24329d = new LinkedHashMap();
        this.f24333h = true;
    }

    public static final Unit c() {
        return Unit.INSTANCE;
    }

    public static final void d(c cVar, a0 a0Var, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            cVar.f24333h = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            cVar.f24333h = false;
        }
    }

    public final Bundle consumeRestoredStateForKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f24332g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f24331f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM4694constructorimpl = d6.b.m4694constructorimpl(bundle);
        Bundle bundleM4751getSavedStateimpl = d6.b.m4695containsimpl(bundleM4694constructorimpl, key) ? d6.b.m4751getSavedStateimpl(bundleM4694constructorimpl, key) : null;
        j.m4816removeimpl(j.m4780constructorimpl(bundle), key);
        if (d6.b.m4772isEmptyimpl(d6.b.m4694constructorimpl(bundle))) {
            this.f24331f = null;
        }
        return bundleM4751getSavedStateimpl;
    }

    @NotNull
    public final Function0<Unit> getOnAttach$savedstate_release() {
        return this.f24327b;
    }

    public final f.b getSavedStateProvider(@NotNull String key) {
        f.b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f24328c) {
            Iterator it = this.f24329d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                f.b bVar2 = (f.b) entry.getValue();
                if (Intrinsics.areEqual(str, key)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean isAllowingSavingState$savedstate_release() {
        return this.f24333h;
    }

    public final boolean isRestored() {
        return this.f24332g;
    }

    public final void performAttach() {
        if (this.f24326a.getLifecycle().getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f24330e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f24327b.invoke();
        this.f24326a.getLifecycle().addObserver(new w() { // from class: e6.a
            @Override // androidx.lifecycle.w
            public final void onStateChanged(a0 a0Var, Lifecycle.Event event) {
                c.d(this.f24324a, a0Var, event);
            }
        });
        this.f24330e = true;
    }

    public final void performRestore$savedstate_release(Bundle bundle) {
        if (!this.f24330e) {
            performAttach();
        }
        if (this.f24326a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f24326a.getLifecycle().getCurrentState()).toString());
        }
        if (this.f24332g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleM4751getSavedStateimpl = null;
        if (bundle != null) {
            Bundle bundleM4694constructorimpl = d6.b.m4694constructorimpl(bundle);
            if (d6.b.m4695containsimpl(bundleM4694constructorimpl, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleM4751getSavedStateimpl = d6.b.m4751getSavedStateimpl(bundleM4694constructorimpl, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f24331f = bundleM4751getSavedStateimpl;
        this.f24332g = true;
    }

    public final void performSave$savedstate_release(@NotNull Bundle outBundle) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Map mapEmptyMap = c1.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(m.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleBundleOf = androidx.core.os.d.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM4780constructorimpl = j.m4780constructorimpl(bundleBundleOf);
        Bundle bundle = this.f24331f;
        if (bundle != null) {
            j.m4784putAllimpl(bundleM4780constructorimpl, bundle);
        }
        synchronized (this.f24328c) {
            try {
                for (Map.Entry entry2 : this.f24329d.entrySet()) {
                    j.m4807putSavedStateimpl(bundleM4780constructorimpl, (String) entry2.getKey(), ((f.b) entry2.getValue()).saveState());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (d6.b.m4772isEmptyimpl(d6.b.m4694constructorimpl(bundleBundleOf))) {
            return;
        }
        j.m4807putSavedStateimpl(j.m4780constructorimpl(outBundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleBundleOf);
    }

    public final void registerSavedStateProvider(@NotNull String key, @NotNull f.b provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (this.f24328c) {
            if (this.f24329d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f24329d.put(key, provider);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setAllowingSavingState$savedstate_release(boolean z10) {
        this.f24333h = z10;
    }

    public final void unregisterSavedStateProvider(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f24328c) {
        }
    }

    public /* synthetic */ c(i iVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, (i10 & 2) != 0 ? new Function0() { // from class: e6.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.c();
            }
        } : function0);
    }
}
