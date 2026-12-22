package androidx.window.layout;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.window.core.Version;
import androidx.window.layout.o;
import androidx.window.layout.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements v {
    public static final boolean DEBUG = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile t f15705c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f15707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f15708b = new CopyOnWriteArrayList();

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f15706d = new ReentrantLock();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t getInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (t.f15705c == null) {
                ReentrantLock reentrantLock = t.f15706d;
                reentrantLock.lock();
                try {
                    if (t.f15705c == null) {
                        t.f15705c = new t(t.Companion.initAndVerifyExtension(context));
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            t tVar = t.f15705c;
            Intrinsics.checkNotNull(tVar);
            return tVar;
        }

        public final o initAndVerifyExtension(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (isSidecarVersionSupported(SidecarCompat.Companion.getSidecarVersion())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.validateExtensionInterface()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public final boolean isSidecarVersionSupported(Version version) {
            return version != null && version.compareTo(Version.Companion.getVERSION_0_1()) >= 0;
        }

        public final void resetInstance() {
            t.f15705c = null;
        }

        public a() {
        }
    }

    public final class b implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f15709a;

        public b(t this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f15709a = this$0;
        }

        @Override // androidx.window.layout.o.a
        @SuppressLint({"SyntheticAccessor"})
        public void onWindowLayoutChanged(@NotNull Activity activity, @NotNull a0 newLayout) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            for (c cVar : this.f15709a.getWindowLayoutChangeCallbacks()) {
                if (Intrinsics.areEqual(cVar.getActivity(), activity)) {
                    cVar.accept(newLayout);
                }
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f15710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f15711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.core.util.b f15712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a0 f15713d;

        public c(@NotNull Activity activity, @NotNull Executor executor, @NotNull androidx.core.util.b callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f15710a = activity;
            this.f15711b = executor;
            this.f15712c = callback;
        }

        public static final void b(c this$0, a0 newLayoutInfo) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(newLayoutInfo, "$newLayoutInfo");
            this$0.f15712c.accept(newLayoutInfo);
        }

        public final void accept(@NotNull final a0 newLayoutInfo) {
            Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
            this.f15713d = newLayoutInfo;
            this.f15711b.execute(new Runnable() { // from class: androidx.window.layout.u
                @Override // java.lang.Runnable
                public final void run() {
                    t.c.b(this.f15714a, newLayoutInfo);
                }
            });
        }

        @NotNull
        public final Activity getActivity() {
            return this.f15710a;
        }

        @NotNull
        public final androidx.core.util.b getCallback() {
            return this.f15712c;
        }

        public final a0 getLastInfo() {
            return this.f15713d;
        }

        public final void setLastInfo(a0 a0Var) {
            this.f15713d = a0Var;
        }
    }

    public t(o oVar) {
        this.f15707a = oVar;
        o oVar2 = this.f15707a;
        if (oVar2 == null) {
            return;
        }
        oVar2.setExtensionCallback(new b(this));
    }

    public static /* synthetic */ void getWindowLayoutChangeCallbacks$annotations() {
    }

    public final void a(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f15708b;
        if (!b0.a0.a(copyOnWriteArrayList) || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((c) it.next()).getActivity(), activity)) {
                    return;
                }
            }
        }
        o oVar = this.f15707a;
        if (oVar == null) {
            return;
        }
        oVar.onWindowLayoutChangeListenerRemoved(activity);
    }

    public final boolean b(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f15708b;
        if (b0.a0.a(copyOnWriteArrayList) && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((c) it.next()).getActivity(), activity)) {
                return true;
            }
        }
        return false;
    }

    public final o getWindowExtension() {
        return this.f15707a;
    }

    @NotNull
    public final CopyOnWriteArrayList<c> getWindowLayoutChangeCallbacks() {
        return this.f15708b;
    }

    @Override // androidx.window.layout.v
    public void registerLayoutChangeCallback(@NotNull Activity activity, @NotNull Executor executor, @NotNull androidx.core.util.b callback) {
        a0 lastInfo;
        Object next;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = f15706d;
        reentrantLock.lock();
        try {
            o windowExtension = getWindowExtension();
            if (windowExtension == null) {
                callback.accept(new a0(kotlin.collections.f0.emptyList()));
                return;
            }
            boolean zB = b(activity);
            c cVar = new c(activity, executor, callback);
            getWindowLayoutChangeCallbacks().add(cVar);
            if (zB) {
                Iterator<T> it = getWindowLayoutChangeCallbacks().iterator();
                while (true) {
                    lastInfo = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(activity, ((c) next).getActivity())) {
                            break;
                        }
                    }
                }
                c cVar2 = (c) next;
                if (cVar2 != null) {
                    lastInfo = cVar2.getLastInfo();
                }
                if (lastInfo != null) {
                    cVar.accept(lastInfo);
                }
            } else {
                windowExtension.onWindowLayoutChangeListenerAdded(activity);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setWindowExtension(o oVar) {
        this.f15707a = oVar;
    }

    @Override // androidx.window.layout.v
    public void unregisterLayoutChangeCallback(@NotNull androidx.core.util.b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (f15706d) {
            try {
                if (getWindowExtension() == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (c callbackWrapper : getWindowLayoutChangeCallbacks()) {
                    if (callbackWrapper.getCallback() == callback) {
                        Intrinsics.checkNotNullExpressionValue(callbackWrapper, "callbackWrapper");
                        arrayList.add(callbackWrapper);
                    }
                }
                getWindowLayoutChangeCallbacks().removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a(((c) it.next()).getActivity());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
