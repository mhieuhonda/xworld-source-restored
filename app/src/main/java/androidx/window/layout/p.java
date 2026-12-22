package androidx.window.layout;

import android.app.Activity;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowLayoutComponent f15688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantLock f15689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f15690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f15691d;

    public static final class a implements Consumer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Activity f15692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ReentrantLock f15693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a0 f15694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f15695d;

        public a(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f15692a = activity;
            this.f15693b = new ReentrantLock();
            this.f15695d = new LinkedHashSet();
        }

        public final void addListener(@NotNull androidx.core.util.b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ReentrantLock reentrantLock = this.f15693b;
            reentrantLock.lock();
            try {
                a0 a0Var = this.f15694c;
                if (a0Var != null) {
                    listener.accept(a0Var);
                }
                this.f15695d.add(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        public /* synthetic */ Consumer andThen(Consumer consumer) {
            return Consumer$CC.$default$andThen(this, consumer);
        }

        public final boolean isEmpty() {
            return this.f15695d.isEmpty();
        }

        public final void removeListener(@NotNull androidx.core.util.b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ReentrantLock reentrantLock = this.f15693b;
            reentrantLock.lock();
            try {
                this.f15695d.remove(listener);
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // java.util.function.Consumer
        public void accept(@NotNull WindowLayoutInfo value) {
            Intrinsics.checkNotNullParameter(value, "value");
            ReentrantLock reentrantLock = this.f15693b;
            reentrantLock.lock();
            try {
                this.f15694c = q.INSTANCE.translate$window_release(this.f15692a, value);
                Iterator it = this.f15695d.iterator();
                while (it.hasNext()) {
                    ((androidx.core.util.b) it.next()).accept(this.f15694c);
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public p(@NotNull WindowLayoutComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.f15688a = component;
        this.f15689b = new ReentrantLock();
        this.f15690c = new LinkedHashMap();
        this.f15691d = new LinkedHashMap();
    }

    @Override // androidx.window.layout.v
    public void registerLayoutChangeCallback(@NotNull Activity activity, @NotNull Executor executor, @NotNull androidx.core.util.b callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f15689b;
        reentrantLock.lock();
        try {
            a aVar = (a) this.f15690c.get(activity);
            if (aVar == null) {
                unit = null;
            } else {
                aVar.addListener(callback);
                this.f15691d.put(callback, activity);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                a aVar2 = new a(activity);
                this.f15690c.put(activity, aVar2);
                this.f15691d.put(callback, activity);
                aVar2.addListener(callback);
                this.f15688a.addWindowLayoutInfoListener(activity, aVar2);
            }
            Unit unit2 = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // androidx.window.layout.v
    public void unregisterLayoutChangeCallback(@NotNull androidx.core.util.b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f15689b;
        reentrantLock.lock();
        try {
            Activity activity = (Activity) this.f15691d.get(callback);
            if (activity == null) {
                reentrantLock.unlock();
                return;
            }
            a aVar = (a) this.f15690c.get(activity);
            if (aVar == null) {
                reentrantLock.unlock();
                return;
            }
            aVar.removeListener(callback);
            if (aVar.isEmpty()) {
                this.f15688a.removeWindowLayoutInfoListener(aVar);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
