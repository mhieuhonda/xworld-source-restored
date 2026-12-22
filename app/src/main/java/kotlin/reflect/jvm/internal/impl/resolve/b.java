package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.z0;

/* JADX INFO: loaded from: classes6.dex */
public class b implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.a f31905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.a f31906c;

    public b(boolean z10, kotlin.reflect.jvm.internal.impl.descriptors.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.a aVar2) {
        this.f31904a = z10;
        this.f31905b = aVar;
        this.f31906c = aVar2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.e.a
    public boolean equals(z0 z0Var, z0 z0Var2) {
        return DescriptorEquivalenceForOverrides.b(this.f31904a, this.f31905b, this.f31906c, z0Var, z0Var2);
    }
}
