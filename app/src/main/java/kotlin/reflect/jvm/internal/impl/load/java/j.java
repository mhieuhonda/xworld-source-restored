package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface j {
    hc.g findClass(@NotNull a aVar);

    hc.u findPackage(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar, boolean z10);

    Set<String> knownClassNamesInPackage(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.name.b f31128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f31129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final hc.g f31130c;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, byte[] bArr, hc.g gVar) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f31128a = classId;
            this.f31129b = bArr;
            this.f31130c = gVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f31128a, aVar.f31128a) && Intrinsics.areEqual(this.f31129b, aVar.f31129b) && Intrinsics.areEqual(this.f31130c, aVar.f31130c);
        }

        @NotNull
        public final kotlin.reflect.jvm.internal.impl.name.b getClassId() {
            return this.f31128a;
        }

        public int hashCode() {
            int iHashCode = this.f31128a.hashCode() * 31;
            byte[] bArr = this.f31129b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            hc.g gVar = this.f31130c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Request(classId=" + this.f31128a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f31129b) + ", outerClass=" + this.f31130c + ')';
        }

        public /* synthetic */ a(kotlin.reflect.jvm.internal.impl.name.b bVar, byte[] bArr, hc.g gVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : gVar);
        }
    }
}
