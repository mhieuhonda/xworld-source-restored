package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f32262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f32263b;

    public p(@NotNull d0 type, p pVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f32262a = type;
        this.f32263b = pVar;
    }

    public final p getPrevious() {
        return this.f32263b;
    }

    @NotNull
    public final d0 getType() {
        return this.f32262a;
    }
}
