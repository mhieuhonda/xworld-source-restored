package v6;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f47094b;

    public a(long j10, @NotNull Function1<? super d, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f47093a = j10;
        this.f47094b = block;
    }

    public final long getAfterVersion() {
        return this.f47093a;
    }

    @NotNull
    public final Function1<d, Unit> getBlock() {
        return this.f47094b;
    }
}
