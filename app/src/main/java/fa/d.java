package fa;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f24690a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull byte[] value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.f24690a = value;
        }

        @NotNull
        public final byte[] component1() {
            return this.f24690a;
        }

        @NotNull
        public final byte[] getValue() {
            return this.f24690a;
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24691a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String value) {
            super(null);
            Intrinsics.checkNotNullParameter(value, "value");
            this.f24691a = value;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f24691a;
            }
            return bVar.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f24691a;
        }

        @NotNull
        public final b copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new b(value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f24691a, ((b) obj).f24691a);
        }

        @NotNull
        public final String getValue() {
            return this.f24691a;
        }

        public int hashCode() {
            return this.f24691a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Text(value=" + this.f24691a + ')';
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public d() {
    }
}
