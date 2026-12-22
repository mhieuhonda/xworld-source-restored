package fa;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f24709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Disposable f24710b;

    public h(@NotNull m webSocket, @NotNull Disposable webSocketDisposable) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(webSocketDisposable, "webSocketDisposable");
        this.f24709a = webSocket;
        this.f24710b = webSocketDisposable;
    }

    public static /* synthetic */ h copy$default(h hVar, m mVar, Disposable disposable, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mVar = hVar.f24709a;
        }
        if ((i10 & 2) != 0) {
            disposable = hVar.f24710b;
        }
        return hVar.copy(mVar, disposable);
    }

    @NotNull
    public final m component1() {
        return this.f24709a;
    }

    @NotNull
    public final Disposable component2() {
        return this.f24710b;
    }

    @NotNull
    public final h copy(@NotNull m webSocket, @NotNull Disposable webSocketDisposable) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(webSocketDisposable, "webSocketDisposable");
        return new h(webSocket, webSocketDisposable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f24709a, hVar.f24709a) && Intrinsics.areEqual(this.f24710b, hVar.f24710b);
    }

    @NotNull
    public final m getWebSocket() {
        return this.f24709a;
    }

    @NotNull
    public final Disposable getWebSocketDisposable() {
        return this.f24710b;
    }

    public int hashCode() {
        return (this.f24709a.hashCode() * 31) + this.f24710b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Session(webSocket=" + this.f24709a + ", webSocketDisposable=" + this.f24710b + ')';
    }
}
