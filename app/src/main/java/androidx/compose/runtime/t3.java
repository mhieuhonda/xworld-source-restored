package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t3 implements w3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8331a;

    public t3(Object obj) {
        this.f8331a = obj;
    }

    public static /* synthetic */ t3 copy$default(t3 t3Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = t3Var.f8331a;
        }
        return t3Var.copy(obj);
    }

    public final Object component1() {
        return this.f8331a;
    }

    @NotNull
    public final t3 copy(Object obj) {
        return new t3(obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t3) && Intrinsics.areEqual(this.f8331a, ((t3) obj).f8331a);
    }

    public final Object getValue() {
        return this.f8331a;
    }

    public int hashCode() {
        Object obj = this.f8331a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // androidx.compose.runtime.w3
    public Object readValue(@NotNull x1 x1Var) {
        return this.f8331a;
    }

    @Override // androidx.compose.runtime.w3
    @NotNull
    public f2 toProvided(@NotNull s sVar) {
        Object obj = this.f8331a;
        return new f2(sVar, obj, obj == null, null, null, null, false);
    }

    @NotNull
    public String toString() {
        return "StaticValueHolder(value=" + this.f8331a + ')';
    }
}
