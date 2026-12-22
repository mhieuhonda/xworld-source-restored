package okio.internal;

import fe.b1;
import fe.c1;
import fe.w0;
import kotlin.jvm.internal.Intrinsics;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f34305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f34306b;

    public j(@NotNull w0 sinkPipe, @NotNull w0 sourcePipe) {
        Intrinsics.checkNotNullParameter(sinkPipe, "sinkPipe");
        Intrinsics.checkNotNullParameter(sourcePipe, "sourcePipe");
        this.f34305a = sinkPipe;
        this.f34306b = sourcePipe;
    }

    @Override // fe.c1
    public void cancel() {
        this.f34306b.cancel();
        this.f34305a.cancel();
    }

    @Override // fe.c1
    @NotNull
    public b1 getSink() {
        return this.f34305a.sink();
    }

    @NotNull
    public final w0 getSinkPipe() {
        return this.f34305a;
    }

    @Override // fe.c1
    @NotNull
    public Source getSource() {
        return this.f34306b.source();
    }

    @NotNull
    public final w0 getSourcePipe() {
        return this.f34306b;
    }
}
