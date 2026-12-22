package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f31921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31922b;

    public f(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, int i10) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f31921a = classId;
        this.f31922b = i10;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b component1() {
        return this.f31921a;
    }

    public final int component2() {
        return this.f31922b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f31921a, fVar.f31921a) && this.f31922b == fVar.f31922b;
    }

    public final int getArrayNestedness() {
        return this.f31922b;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b getClassId() {
        return this.f31921a;
    }

    public int hashCode() {
        return (this.f31921a.hashCode() * 31) + this.f31922b;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f31922b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f31921a);
        int i12 = this.f31922b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
