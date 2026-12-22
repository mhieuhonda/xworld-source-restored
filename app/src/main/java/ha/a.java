package ha;

import com.tinder.scarlet.internal.connection.Connection;
import fa.b;
import fa.c;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends DisposableSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Connection.StateManager f25458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f25459b;

    public a(@NotNull Connection.StateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f25458a = stateManager;
        this.f25459b = new AtomicInteger();
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onComplete() {
        this.f25458a.handleEvent(b.a.C0365b.INSTANCE);
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber
    public void onStart() {
        request(1L);
    }

    public final void requestNext() {
        if (this.f25459b.get() == 0) {
            this.f25459b.incrementAndGet();
            request(1L);
        }
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    @NotNull
    /* JADX INFO: renamed from: onError, reason: merged with bridge method [inline-methods] */
    public Void mo4856onError(@NotNull Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw throwable;
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onNext(@NotNull c.a lifecycleState) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        if (this.f25459b.decrementAndGet() < 0) {
            this.f25459b.set(0);
        }
        this.f25458a.handleEvent(new b.a.C0364a(lifecycleState));
    }
}
