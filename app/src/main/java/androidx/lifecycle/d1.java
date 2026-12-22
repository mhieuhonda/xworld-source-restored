package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f14174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f14175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f14176c;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c0 f14177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lifecycle.Event f14178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14179c;

        public a(@NotNull c0 registry, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.f14177a = registry;
            this.f14178b = event;
        }

        @NotNull
        public final Lifecycle.Event getEvent() {
            return this.f14178b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f14179c) {
                return;
            }
            this.f14177a.handleLifecycleEvent(this.f14178b);
            this.f14179c = true;
        }
    }

    public d1(@NotNull a0 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f14174a = new c0(provider);
        this.f14175b = new Handler();
    }

    public final void a(Lifecycle.Event event) {
        a aVar = this.f14176c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f14174a, event);
        this.f14176c = aVar2;
        Handler handler = this.f14175b;
        Intrinsics.checkNotNull(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    @NotNull
    public Lifecycle getLifecycle() {
        return this.f14174a;
    }

    public void onServicePreSuperOnBind() {
        a(Lifecycle.Event.ON_START);
    }

    public void onServicePreSuperOnCreate() {
        a(Lifecycle.Event.ON_CREATE);
    }

    public void onServicePreSuperOnDestroy() {
        a(Lifecycle.Event.ON_STOP);
        a(Lifecycle.Event.ON_DESTROY);
    }

    public void onServicePreSuperOnStart() {
        a(Lifecycle.Event.ON_START);
    }
}
