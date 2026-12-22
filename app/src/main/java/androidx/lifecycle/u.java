package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f14257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lifecycle.State f14258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f14259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f14260d;

    public u(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State minState, @NotNull l dispatchQueue, @NotNull final Job parentJob) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minState, "minState");
        Intrinsics.checkNotNullParameter(dispatchQueue, "dispatchQueue");
        Intrinsics.checkNotNullParameter(parentJob, "parentJob");
        this.f14257a = lifecycle;
        this.f14258b = minState;
        this.f14259c = dispatchQueue;
        w wVar = new w() { // from class: androidx.lifecycle.t
            @Override // androidx.lifecycle.w
            public final void onStateChanged(a0 a0Var, Lifecycle.Event event) {
                u.b(this.f14251a, parentJob, a0Var, event);
            }
        };
        this.f14260d = wVar;
        if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            lifecycle.addObserver(wVar);
        } else {
            Job.DefaultImpls.cancel$default(parentJob, (CancellationException) null, 1, (Object) null);
            finish();
        }
    }

    public static final void b(u uVar, Job job, a0 source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "<unused var>");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            uVar.finish();
        } else if (source.getLifecycle().getCurrentState().compareTo(uVar.f14258b) < 0) {
            uVar.f14259c.pause();
        } else {
            uVar.f14259c.resume();
        }
    }

    public final void finish() {
        this.f14257a.removeObserver(this.f14260d);
        this.f14259c.finish();
    }
}
