package androidx.lifecycle;

import android.os.Bundle;
import d6.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d6.f f14270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f14272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.i f14273d;

    public z0(@NotNull d6.f savedStateRegistry, @NotNull final t1 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f14270a = savedStateRegistry;
        this.f14273d = kotlin.j.lazy(new Function0() { // from class: androidx.lifecycle.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return z0.c(viewModelStoreOwner);
            }
        });
    }

    public static final a1 c(t1 t1Var) {
        return w0.getSavedStateHandlesVM(t1Var);
    }

    public final a1 b() {
        return (a1) this.f14273d.getValue();
    }

    public final Bundle consumeRestoredStateForKey(@NotNull String key) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(key, "key");
        performRestore();
        Bundle bundle = this.f14272c;
        if (bundle == null || !d6.b.m4695containsimpl(d6.b.m4694constructorimpl(bundle), key)) {
            return null;
        }
        Bundle bundleM4756getSavedStateOrNullimpl = d6.b.m4756getSavedStateOrNullimpl(d6.b.m4694constructorimpl(bundle), key);
        if (bundleM4756getSavedStateOrNullimpl == null) {
            Map mapEmptyMap = kotlin.collections.c1.emptyMap();
            if (mapEmptyMap.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                for (Map.Entry entry : mapEmptyMap.entrySet()) {
                    arrayList.add(kotlin.m.to((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            bundleM4756getSavedStateOrNullimpl = androidx.core.os.d.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            d6.j.m4780constructorimpl(bundleM4756getSavedStateOrNullimpl);
        }
        d6.j.m4816removeimpl(d6.j.m4780constructorimpl(bundle), key);
        if (d6.b.m4772isEmptyimpl(d6.b.m4694constructorimpl(bundle))) {
            this.f14272c = null;
        }
        return bundleM4756getSavedStateOrNullimpl;
    }

    public final void performRestore() {
        Pair[] pairArr;
        if (this.f14271b) {
            return;
        }
        Bundle bundleConsumeRestoredStateForKey = this.f14270a.consumeRestoredStateForKey(w0.SAVED_STATE_KEY);
        Map mapEmptyMap = kotlin.collections.c1.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(kotlin.m.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleBundleOf = androidx.core.os.d.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM4780constructorimpl = d6.j.m4780constructorimpl(bundleBundleOf);
        Bundle bundle = this.f14272c;
        if (bundle != null) {
            d6.j.m4784putAllimpl(bundleM4780constructorimpl, bundle);
        }
        if (bundleConsumeRestoredStateForKey != null) {
            d6.j.m4784putAllimpl(bundleM4780constructorimpl, bundleConsumeRestoredStateForKey);
        }
        this.f14272c = bundleBundleOf;
        this.f14271b = true;
        b();
    }

    @Override // d6.f.b
    @NotNull
    public Bundle saveState() {
        Pair[] pairArr;
        Map mapEmptyMap = kotlin.collections.c1.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList.add(kotlin.m.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleBundleOf = androidx.core.os.d.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundleM4780constructorimpl = d6.j.m4780constructorimpl(bundleBundleOf);
        Bundle bundle = this.f14272c;
        if (bundle != null) {
            d6.j.m4784putAllimpl(bundleM4780constructorimpl, bundle);
        }
        for (Map.Entry<String, t0> entry2 : b().getHandles().entrySet()) {
            String key = entry2.getKey();
            Bundle bundleSaveState = entry2.getValue().savedStateProvider().saveState();
            if (!d6.b.m4772isEmptyimpl(d6.b.m4694constructorimpl(bundleSaveState))) {
                d6.j.m4807putSavedStateimpl(bundleM4780constructorimpl, key, bundleSaveState);
            }
        }
        this.f14271b = false;
        return bundleBundleOf;
    }
}
