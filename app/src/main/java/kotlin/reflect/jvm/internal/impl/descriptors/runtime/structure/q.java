package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends e implements hc.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31032b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object value) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f31032b = value;
    }

    @Override // hc.o
    @NotNull
    public Object getValue() {
        return this.f31032b;
    }
}
