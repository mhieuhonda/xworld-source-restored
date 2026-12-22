package ha;

import com.tinder.scarlet.internal.connection.Connection;
import fa.b;
import fa.m;
import io.reactivex.subscribers.DisposableSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends DisposableSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Connection.StateManager f25461a;

    public c(@NotNull Connection.StateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f25461a = stateManager;
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onComplete() {
        this.f25461a.handleEvent(b.d.C0367b.INSTANCE);
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    @NotNull
    /* JADX INFO: renamed from: onError, reason: merged with bridge method [inline-methods] */
    public Void mo4856onError(@NotNull Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw throwable;
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onNext(@NotNull m.a webSocketEvent) {
        Intrinsics.checkNotNullParameter(webSocketEvent, "webSocketEvent");
        this.f25461a.handleEvent(new b.d.a(webSocketEvent));
    }
}
