package androidx.core.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f12545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12546b;

    public g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12545a = new Object[i10];
    }

    public final boolean a(Object obj) {
        int i10 = this.f12546b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f12545a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.f
    public Object acquire() {
        int i10 = this.f12546b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f12545a[i11];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f12545a[i11] = null;
        this.f12546b--;
        return obj;
    }

    @Override // androidx.core.util.f
    public boolean release(@NotNull Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (a(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f12546b;
        Object[] objArr = this.f12545a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.f12546b = i10 + 1;
        return true;
    }
}
