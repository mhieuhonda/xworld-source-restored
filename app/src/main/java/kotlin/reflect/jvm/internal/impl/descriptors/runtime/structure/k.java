package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends e implements hc.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f31026b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Class<?> klass) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f31026b = klass;
    }

    @Override // hc.h
    @NotNull
    public hc.x getReferencedType() {
        return x.Factory.create(this.f31026b);
    }
}
