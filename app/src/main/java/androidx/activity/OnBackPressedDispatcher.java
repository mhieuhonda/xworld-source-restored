package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.core.util.b f491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.collections.m f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedCallback f494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public OnBackInvokedDispatcher f495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f497h;

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public static final void b(Function0 function0) {
            function0.invoke();
        }

        @NotNull
        public final OnBackInvokedCallback createOnBackInvokedCallback(@NotNull final Function0<Unit> onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.h0
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.b(onBackInvoked);
                }
            };
        }

        public final void registerOnBackInvokedCallback(@NotNull Object dispatcher, int i10, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void unregisterOnBackInvokedCallback(@NotNull Object dispatcher, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$addCallback$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class C07311 extends FunctionReferenceImpl implements Function0<Unit> {
        public C07311(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((OnBackPressedDispatcher) this.receiver).e();
        }
    }

    public static final class b {

        @NotNull
        public static final b INSTANCE = new b();

        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Function1 f498a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Function1 f499b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Function0 f500c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Function0 f501d;

            public a(Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
                this.f498a = function1;
                this.f499b = function12;
                this.f500c = function0;
                this.f501d = function02;
            }

            public void onBackCancelled() {
                this.f501d.invoke();
            }

            public void onBackInvoked() {
                this.f500c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f499b.invoke(new androidx.activity.c(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f498a.invoke(new androidx.activity.c(backEvent));
            }
        }

        @NotNull
        public final OnBackInvokedCallback createOnBackAnimationCallback(@NotNull Function1<? super androidx.activity.c, Unit> onBackStarted, @NotNull Function1<? super androidx.activity.c, Unit> onBackProgressed, @NotNull Function0<Unit> onBackInvoked, @NotNull Function0<Unit> onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    public final class c implements androidx.lifecycle.w, androidx.activity.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g0 f503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.activity.d f504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f505d;

        public c(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, @NotNull Lifecycle lifecycle, g0 onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f505d = onBackPressedDispatcher;
            this.f502a = lifecycle;
            this.f503b = onBackPressedCallback;
            lifecycle.addObserver(this);
        }

        @Override // androidx.activity.d
        public void cancel() {
            this.f502a.removeObserver(this);
            this.f503b.removeCancellable(this);
            androidx.activity.d dVar = this.f504c;
            if (dVar != null) {
                dVar.cancel();
            }
            this.f504c = null;
        }

        @Override // androidx.lifecycle.w
        public void onStateChanged(@NotNull androidx.lifecycle.a0 source, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.f504c = this.f505d.addCancellableCallback$activity_release(this.f503b);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.d dVar = this.f504c;
                if (dVar != null) {
                    dVar.cancel();
                }
            }
        }
    }

    public final class d implements androidx.activity.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g0 f506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f507b;

        public d(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, g0 onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f507b = onBackPressedDispatcher;
            this.f506a = onBackPressedCallback;
        }

        @Override // androidx.activity.d
        public void cancel() {
            this.f507b.f492c.remove(this.f506a);
            if (Intrinsics.areEqual(this.f507b.f493d, this.f506a)) {
                this.f506a.handleOnBackCancelled();
                this.f507b.f493d = null;
            }
            this.f506a.removeCancellable(this);
            Function0<Unit> enabledChangedCallback$activity_release = this.f506a.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.f506a.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnBackPressedDispatcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void a() {
        Object objPrevious;
        g0 g0Var = this.f493d;
        if (g0Var == null) {
            kotlin.collections.m mVar = this.f492c;
            ListIterator<E> listIterator = mVar.listIterator(mVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((g0) objPrevious).isEnabled()) {
                        break;
                    }
                }
            }
            g0Var = (g0) objPrevious;
        }
        this.f493d = null;
        if (g0Var != null) {
            g0Var.handleOnBackCancelled();
        }
    }

    public final void addCallback(@NotNull g0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        addCancellableCallback$activity_release(onBackPressedCallback);
    }

    @NotNull
    public final androidx.activity.d addCancellableCallback$activity_release(@NotNull g0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        this.f492c.add(onBackPressedCallback);
        d dVar = new d(this, onBackPressedCallback);
        onBackPressedCallback.addCancellable(dVar);
        e();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return dVar;
    }

    public final void b(androidx.activity.c cVar) {
        Object objPrevious;
        g0 g0Var = this.f493d;
        if (g0Var == null) {
            kotlin.collections.m mVar = this.f492c;
            ListIterator<E> listIterator = mVar.listIterator(mVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((g0) objPrevious).isEnabled()) {
                        break;
                    }
                }
            }
            g0Var = (g0) objPrevious;
        }
        if (g0Var != null) {
            g0Var.handleOnBackProgressed(cVar);
        }
    }

    public final void c(androidx.activity.c cVar) {
        Object objPrevious;
        kotlin.collections.m mVar = this.f492c;
        ListIterator<E> listIterator = mVar.listIterator(mVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((g0) objPrevious).isEnabled()) {
                    break;
                }
            }
        }
        g0 g0Var = (g0) objPrevious;
        if (this.f493d != null) {
            a();
        }
        this.f493d = g0Var;
        if (g0Var != null) {
            g0Var.handleOnBackStarted(cVar);
        }
    }

    public final void d(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f495f;
        OnBackInvokedCallback onBackInvokedCallback = this.f494e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f496g) {
            a.INSTANCE.registerOnBackInvokedCallback(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f496g = true;
        } else {
            if (z10 || !this.f496g) {
                return;
            }
            a.INSTANCE.unregisterOnBackInvokedCallback(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f496g = false;
        }
    }

    public final void dispatchOnBackCancelled() {
        a();
    }

    public final void dispatchOnBackProgressed(@NotNull androidx.activity.c backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        b(backEvent);
    }

    public final void dispatchOnBackStarted(@NotNull androidx.activity.c backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        c(backEvent);
    }

    public final void e() {
        boolean z10 = this.f497h;
        kotlin.collections.m mVar = this.f492c;
        boolean z11 = false;
        if (!b0.a0.a(mVar) || !mVar.isEmpty()) {
            Iterator<E> it = mVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((g0) it.next()).isEnabled()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f497h = z11;
        if (z11 != z10) {
            androidx.core.util.b bVar = this.f491b;
            if (bVar != null) {
                bVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                d(z11);
            }
        }
    }

    public final boolean hasEnabledCallbacks() {
        return this.f497h;
    }

    public final void onBackPressed() {
        Object objPrevious;
        g0 g0Var = this.f493d;
        if (g0Var == null) {
            kotlin.collections.m mVar = this.f492c;
            ListIterator<E> listIterator = mVar.listIterator(mVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (((g0) objPrevious).isEnabled()) {
                        break;
                    }
                }
            }
            g0Var = (g0) objPrevious;
        }
        this.f493d = null;
        if (g0Var != null) {
            g0Var.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.f490a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void setOnBackInvokedDispatcher(@NotNull OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.f495f = invoker;
        d(this.f497h);
    }

    public OnBackPressedDispatcher(Runnable runnable, androidx.core.util.b bVar) {
        this.f490a = runnable;
        this.f491b = bVar;
        this.f492c = new kotlin.collections.m();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f494e = i10 >= 34 ? b.INSTANCE.createOnBackAnimationCallback(new Function1<androidx.activity.c, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(androidx.activity.c cVar) {
                    invoke2(cVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.activity.c backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.c(backEvent);
                }
            }, new Function1<androidx.activity.c, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(androidx.activity.c cVar) {
                    invoke2(cVar);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.activity.c backEvent) {
                    Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                    OnBackPressedDispatcher.this.b(backEvent);
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OnBackPressedDispatcher.this.onBackPressed();
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OnBackPressedDispatcher.this.a();
                }
            }) : a.INSTANCE.createOnBackInvokedCallback(new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OnBackPressedDispatcher.this.onBackPressed();
                }
            });
        }
    }

    public final void addCallback(@NotNull androidx.lifecycle.a0 owner, @NotNull g0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new c(this, lifecycle, onBackPressedCallback));
        e();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new C07311(this));
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable);
    }
}
