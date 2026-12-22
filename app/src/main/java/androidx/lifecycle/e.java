package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o[] f14180a;

    public e(@NotNull o[] generatedAdapters) {
        Intrinsics.checkNotNullParameter(generatedAdapters, "generatedAdapters");
        this.f14180a = generatedAdapters;
    }

    @Override // androidx.lifecycle.w
    public void onStateChanged(@NotNull a0 source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        new j0();
        o[] oVarArr = this.f14180a;
        if (oVarArr.length > 0) {
            o oVar = oVarArr[0];
            throw null;
        }
        if (oVarArr.length <= 0) {
            return;
        }
        o oVar2 = oVarArr[0];
        throw null;
    }
}
