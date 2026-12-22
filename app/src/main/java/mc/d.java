package mc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f33116b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f33115a = name;
            this.f33116b = desc;
        }

        @Override // mc.d
        @NotNull
        public String asString() {
            return getName() + kotlinx.serialization.json.internal.b.COLON + getDesc();
        }

        @NotNull
        public final String component1() {
            return this.f33115a;
        }

        @NotNull
        public final String component2() {
            return this.f33116b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f33115a, aVar.f33115a) && Intrinsics.areEqual(this.f33116b, aVar.f33116b);
        }

        @Override // mc.d
        @NotNull
        public String getDesc() {
            return this.f33116b;
        }

        @Override // mc.d
        @NotNull
        public String getName() {
            return this.f33115a;
        }

        public int hashCode() {
            return (this.f33115a.hashCode() * 31) + this.f33116b.hashCode();
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f33117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f33118b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String name, @NotNull String desc) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.f33117a = name;
            this.f33118b = desc;
        }

        @Override // mc.d
        @NotNull
        public String asString() {
            return getName() + getDesc();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f33117a, bVar.f33117a) && Intrinsics.areEqual(this.f33118b, bVar.f33118b);
        }

        @Override // mc.d
        @NotNull
        public String getDesc() {
            return this.f33118b;
        }

        @Override // mc.d
        @NotNull
        public String getName() {
            return this.f33117a;
        }

        public int hashCode() {
            return (this.f33117a.hashCode() * 31) + this.f33118b.hashCode();
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String asString();

    @NotNull
    public abstract String getDesc();

    @NotNull
    public abstract String getName();

    @NotNull
    public final String toString() {
        return asString();
    }

    public d() {
    }
}
