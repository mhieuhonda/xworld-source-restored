package ha;

import com.tinder.scarlet.internal.connection.Connection;
import fa.b;
import io.reactivex.subscribers.DisposableSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends DisposableSubscriber {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Connection.StateManager f25460a;

    public b(@NotNull Connection.StateManager stateManager) {
        Intrinsics.checkNotNullParameter(stateManager, "stateManager");
        this.f25460a = stateManager;
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public /* bridge */ /* synthetic */ void onNext(Object obj) {
        onNext(((Number) obj).longValue());
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    @NotNull
    /* JADX INFO: renamed from: onError, reason: merged with bridge method [inline-methods] */
    public Void mo4856onError(@NotNull Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        throw throwable;
    }

    public void onNext(long j10) {
        this.f25460a.handleEvent(b.C0366b.INSTANCE);
    }

    @Override // io.reactivex.subscribers.DisposableSubscriber, io.reactivex.FlowableSubscriber, gk.c
    public void onComplete() {
    }
}
