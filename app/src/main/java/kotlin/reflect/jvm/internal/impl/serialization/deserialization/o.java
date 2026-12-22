package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f32153f;

    public o(Object obj, Object obj2, Object obj3, Object obj4, @NotNull String filePath, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f32148a = obj;
        this.f32149b = obj2;
        this.f32150c = obj3;
        this.f32151d = obj4;
        this.f32152e = filePath;
        this.f32153f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.areEqual(this.f32148a, oVar.f32148a) && Intrinsics.areEqual(this.f32149b, oVar.f32149b) && Intrinsics.areEqual(this.f32150c, oVar.f32150c) && Intrinsics.areEqual(this.f32151d, oVar.f32151d) && Intrinsics.areEqual(this.f32152e, oVar.f32152e) && Intrinsics.areEqual(this.f32153f, oVar.f32153f);
    }

    public int hashCode() {
        Object obj = this.f32148a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f32149b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f32150c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f32151d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f32152e.hashCode()) * 31) + this.f32153f.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f32148a + ", compilerVersion=" + this.f32149b + ", languageVersion=" + this.f32150c + ", expectedVersion=" + this.f32151d + ", filePath=" + this.f32152e + ", classId=" + this.f32153f + ')';
    }
}
