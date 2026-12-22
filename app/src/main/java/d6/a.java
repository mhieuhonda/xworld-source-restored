package d6;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.w;
import d6.f;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.c1;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements w {

    @NotNull
    public static final String CLASSES_KEY = "classes_to_restore";

    @NotNull
    public static final String COMPONENT_KEY = "androidx.savedstate.Restarter";

    @NotNull
    public static final C0350a Companion = new C0350a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24027a;

    /* JADX INFO: renamed from: d6.a$a, reason: collision with other inner class name */
    public static final class C0350a {
        public /* synthetic */ C0350a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0350a() {
        }
    }

    public static final class b implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set f24028a;

        public b(@NotNull f registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            this.f24028a = new LinkedHashSet();
            registry.registerSavedStateProvider(a.COMPONENT_KEY, this);
        }

        public final void add(@NotNull String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f24028a.add(className);
        }

        @Override // d6.f.b
        @NotNull
        public Bundle saveState() {
            Pair[] pairArr;
            Map mapEmptyMap = c1.emptyMap();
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
            j.m4815putStringListimpl(j.m4780constructorimpl(bundleBundleOf), a.CLASSES_KEY, p0.toList(this.f24028a));
            return bundleBundleOf;
        }
    }

    public a(@NotNull i owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f24027a = owner;
    }

    public final void a(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, a.class.getClassLoader()).asSubclass(f.a.class);
            Intrinsics.checkNotNull(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    Intrinsics.checkNotNull(objNewInstance);
                    ((f.a) objNewInstance).onRecreated(this.f24027a);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.w
    public void onStateChanged(@NotNull a0 source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().removeObserver(this);
        Bundle bundleConsumeRestoredStateForKey = this.f24027a.getSavedStateRegistry().consumeRestoredStateForKey(COMPONENT_KEY);
        if (bundleConsumeRestoredStateForKey == null) {
            return;
        }
        List<String> listM4769getStringListOrNullimpl = d6.b.m4769getStringListOrNullimpl(d6.b.m4694constructorimpl(bundleConsumeRestoredStateForKey), CLASSES_KEY);
        if (listM4769getStringListOrNullimpl == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = listM4769getStringListOrNullimpl.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
