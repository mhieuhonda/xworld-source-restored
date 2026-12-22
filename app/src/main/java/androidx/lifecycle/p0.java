package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements a0 {
    public static final long TIMEOUT_MS = 700;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14226b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f14229e;

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p0 f14224i = new p0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14227c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14228d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f14230f = new c0(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Runnable f14231g = new Runnable() { // from class: androidx.lifecycle.o0
        @Override // java.lang.Runnable
        public final void run() {
            p0.b(this.f14223a);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r0.a f14232h = new d();

    public static final class a {

        @NotNull
        public static final a INSTANCE = new a();

        public static final void registerActivityLifecycleCallbacks(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getTIMEOUT_MS$lifecycle_process_release$annotations() {
        }

        @NotNull
        public final a0 get() {
            return p0.f14224i;
        }

        public final void init$lifecycle_process_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            p0.f14224i.attach$lifecycle_process_release(context);
        }

        public b() {
        }
    }

    public static final class c extends m {

        public static final class a extends m {
            final /* synthetic */ p0 this$0;

            public a(p0 p0Var) {
                this.this$0 = p0Var;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.activityResumed$lifecycle_process_release();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.this$0.activityStarted$lifecycle_process_release();
            }
        }

        public c() {
        }

        @Override // androidx.lifecycle.m, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                r0.INSTANCE.get(activity).setProcessListener(p0.this.f14232h);
            }
        }

        @Override // androidx.lifecycle.m, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            p0.this.activityPaused$lifecycle_process_release();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            a.registerActivityLifecycleCallbacks(activity, new a(p0.this));
        }

        @Override // androidx.lifecycle.m, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            p0.this.activityStopped$lifecycle_process_release();
        }
    }

    public static final class d implements r0.a {
        public d() {
        }

        @Override // androidx.lifecycle.r0.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.r0.a
        public void onResume() {
            p0.this.activityResumed$lifecycle_process_release();
        }

        @Override // androidx.lifecycle.r0.a
        public void onStart() {
            p0.this.activityStarted$lifecycle_process_release();
        }
    }

    public static final void b(p0 p0Var) {
        p0Var.dispatchPauseIfNeeded$lifecycle_process_release();
        p0Var.dispatchStopIfNeeded$lifecycle_process_release();
    }

    @NotNull
    public static final a0 get() {
        return Companion.get();
    }

    public final void activityPaused$lifecycle_process_release() {
        int i10 = this.f14226b - 1;
        this.f14226b = i10;
        if (i10 == 0) {
            Handler handler = this.f14229e;
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(this.f14231g, 700L);
        }
    }

    public final void activityResumed$lifecycle_process_release() {
        int i10 = this.f14226b + 1;
        this.f14226b = i10;
        if (i10 == 1) {
            if (this.f14227c) {
                this.f14230f.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                this.f14227c = false;
            } else {
                Handler handler = this.f14229e;
                Intrinsics.checkNotNull(handler);
                handler.removeCallbacks(this.f14231g);
            }
        }
    }

    public final void activityStarted$lifecycle_process_release() {
        int i10 = this.f14225a + 1;
        this.f14225a = i10;
        if (i10 == 1 && this.f14228d) {
            this.f14230f.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.f14228d = false;
        }
    }

    public final void activityStopped$lifecycle_process_release() {
        this.f14225a--;
        dispatchStopIfNeeded$lifecycle_process_release();
    }

    public final void attach$lifecycle_process_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14229e = new Handler();
        this.f14230f.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void dispatchPauseIfNeeded$lifecycle_process_release() {
        if (this.f14226b == 0) {
            this.f14227c = true;
            this.f14230f.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void dispatchStopIfNeeded$lifecycle_process_release() {
        if (this.f14225a == 0 && this.f14227c) {
            this.f14230f.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            this.f14228d = true;
        }
    }

    @Override // androidx.lifecycle.a0, d6.i, androidx.activity.j0
    @NotNull
    public Lifecycle getLifecycle() {
        return this.f14230f;
    }
}
