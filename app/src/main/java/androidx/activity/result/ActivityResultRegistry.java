package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a0;
import androidx.lifecycle.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f584h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f585a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f586b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f587c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f588d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Map f589e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f590f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f591g = new Bundle();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.activity.result.a f592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n1.a f593b;

        public a(@NotNull androidx.activity.result.a callback, @NotNull n1.a contract) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.f592a = callback;
            this.f593b = contract;
        }

        @NotNull
        public final androidx.activity.result.a getCallback() {
            return this.f592a;
        }

        @NotNull
        public final n1.a getContract() {
            return this.f593b;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f595b;

        public c(@NotNull Lifecycle lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.f594a = lifecycle;
            this.f595b = new ArrayList();
        }

        public final void addObserver(@NotNull w observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.f594a.addObserver(observer);
            this.f595b.add(observer);
        }

        public final void clearObservers() {
            Iterator it = this.f595b.iterator();
            while (it.hasNext()) {
                this.f594a.removeObserver((w) it.next());
            }
            this.f595b.clear();
        }

        @NotNull
        public final Lifecycle getLifecycle() {
            return this.f594a;
        }
    }

    public static final class d extends androidx.activity.result.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n1.a f598c;

        public d(String str, n1.a aVar) {
            this.f597b = str;
            this.f598c = aVar;
        }

        @Override // androidx.activity.result.c
        public n1.a getContract() {
            return this.f598c;
        }

        @Override // androidx.activity.result.c
        public void launch(I i10, androidx.core.app.c cVar) throws Exception {
            Object obj = ActivityResultRegistry.this.f586b.get(this.f597b);
            n1.a aVar = this.f598c;
            if (obj != null) {
                int iIntValue = ((Number) obj).intValue();
                ActivityResultRegistry.this.f588d.add(this.f597b);
                try {
                    ActivityResultRegistry.this.onLaunch(iIntValue, this.f598c, i10, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f588d.remove(this.f597b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.c
        public void unregister() {
            ActivityResultRegistry.this.unregister$activity_release(this.f597b);
        }
    }

    public static final class e extends androidx.activity.result.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n1.a f601c;

        public e(String str, n1.a aVar) {
            this.f600b = str;
            this.f601c = aVar;
        }

        @Override // androidx.activity.result.c
        public n1.a getContract() {
            return this.f601c;
        }

        @Override // androidx.activity.result.c
        public void launch(I i10, androidx.core.app.c cVar) throws Exception {
            Object obj = ActivityResultRegistry.this.f586b.get(this.f600b);
            n1.a aVar = this.f601c;
            if (obj != null) {
                int iIntValue = ((Number) obj).intValue();
                ActivityResultRegistry.this.f588d.add(this.f600b);
                try {
                    ActivityResultRegistry.this.onLaunch(iIntValue, this.f601c, i10, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f588d.remove(this.f600b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // androidx.activity.result.c
        public void unregister() {
            ActivityResultRegistry.this.unregister$activity_release(this.f600b);
        }
    }

    public static final void e(ActivityResultRegistry activityResultRegistry, String str, androidx.activity.result.a aVar, n1.a aVar2, a0 a0Var, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(a0Var, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                activityResultRegistry.f589e.remove(str);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    activityResultRegistry.unregister$activity_release(str);
                    return;
                }
                return;
            }
        }
        activityResultRegistry.f589e.put(str, new a(aVar, aVar2));
        if (activityResultRegistry.f590f.containsKey(str)) {
            Object obj = activityResultRegistry.f590f.get(str);
            activityResultRegistry.f590f.remove(str);
            aVar.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.c.getParcelable(activityResultRegistry.f591g, str, ActivityResult.class);
        if (activityResult != null) {
            activityResultRegistry.f591g.remove(str);
            aVar.onActivityResult(aVar2.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
    }

    public final void b(int i10, String str) {
        this.f585a.put(Integer.valueOf(i10), str);
        this.f586b.put(str, Integer.valueOf(i10));
    }

    public final void c(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.getCallback() : null) == null || !this.f588d.contains(str)) {
            this.f590f.remove(str);
            this.f591g.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            aVar.getCallback().onActivityResult(aVar.getContract().parseResult(i10, intent));
            this.f588d.remove(str);
        }
    }

    public final int d() {
        for (Number number : SequencesKt__SequencesKt.generateSequence(new Function0<Integer>() { // from class: androidx.activity.result.ActivityResultRegistry$generateRandomNumber$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(Random.INSTANCE.nextInt(2147418112) + 65536);
            }
        })) {
            if (!this.f585a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final boolean dispatchResult(int i10, int i11, Intent intent) {
        String str = (String) this.f585a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        c(str, i11, intent, (a) this.f589e.get(str));
        return true;
    }

    public final void f(String str) {
        if (((Integer) this.f586b.get(str)) != null) {
            return;
        }
        b(d(), str);
    }

    public abstract <I, O> void onLaunch(int i10, @NotNull n1.a aVar, I i11, androidx.core.app.c cVar);

    public final void onRestoreInstanceState(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f588d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f591g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f586b.containsKey(str)) {
                Integer num = (Integer) this.f586b.remove(str);
                if (!this.f591g.containsKey(str)) {
                    TypeIntrinsics.asMutableMap(this.f585a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(str2, "keys[i]");
            b(iIntValue, str2);
        }
    }

    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f586b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f586b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f588d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f591g));
    }

    @NotNull
    public final <I, O> androidx.activity.result.c register(@NotNull final String key, @NotNull a0 lifecycleOwner, @NotNull final n1.a contract, @NotNull final androidx.activity.result.a callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        f(key);
        c cVar = (c) this.f587c.get(key);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.addObserver(new w() { // from class: androidx.activity.result.d
            @Override // androidx.lifecycle.w
            public final void onStateChanged(a0 a0Var, Lifecycle.Event event) {
                ActivityResultRegistry.e(this.f606a, key, callback, contract, a0Var, event);
            }
        });
        this.f587c.put(key, cVar);
        return new d(key, contract);
    }

    public final void unregister$activity_release(@NotNull String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f588d.contains(key) && (num = (Integer) this.f586b.remove(key)) != null) {
            this.f585a.remove(num);
        }
        this.f589e.remove(key);
        if (this.f590f.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + this.f590f.get(key));
            this.f590f.remove(key);
        }
        if (this.f591g.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((ActivityResult) androidx.core.os.c.getParcelable(this.f591g, key, ActivityResult.class)));
            this.f591g.remove(key);
        }
        c cVar = (c) this.f587c.get(key);
        if (cVar != null) {
            cVar.clearObservers();
            this.f587c.remove(key);
        }
    }

    public final <O> boolean dispatchResult(int i10, O o10) {
        String str = (String) this.f585a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f589e.get(str);
        if ((aVar != null ? aVar.getCallback() : null) == null) {
            this.f591g.remove(str);
            this.f590f.put(str, o10);
            return true;
        }
        androidx.activity.result.a callback = aVar.getCallback();
        Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f588d.remove(str)) {
            return true;
        }
        callback.onActivityResult(o10);
        return true;
    }

    @NotNull
    public final <I, O> androidx.activity.result.c register(@NotNull String key, @NotNull n1.a contract, @NotNull androidx.activity.result.a callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        f(key);
        this.f589e.put(key, new a(callback, contract));
        if (this.f590f.containsKey(key)) {
            Object obj = this.f590f.get(key);
            this.f590f.remove(key);
            callback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.c.getParcelable(this.f591g, key, ActivityResult.class);
        if (activityResult != null) {
            this.f591g.remove(key);
            callback.onActivityResult(contract.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
        return new e(key, contract);
    }
}
