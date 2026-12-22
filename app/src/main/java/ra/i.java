package ra;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ra.h;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f45181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f45182b;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    @NotNull
    public static final i ANY_VERSION = new i(null, null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final i atLeast(String str) {
            return atLeast(h.Companion.parse(str));
        }

        @NotNull
        public final i atMost(String str) {
            return atMost(h.Companion.parse(str));
        }

        @NotNull
        public final i between(String str, String str2) {
            h.a aVar = h.Companion;
            return new i(aVar.parse(str), aVar.parse(str2));
        }

        public a() {
        }

        @NotNull
        public final i atLeast(h hVar) {
            return new i(hVar, null);
        }

        @NotNull
        public final i atMost(h hVar) {
            return new i(null, hVar);
        }
    }

    public i(h hVar, h hVar2) {
        this.f45181a = hVar;
        this.f45182b = hVar2;
    }

    @NotNull
    public static final i atLeast(h hVar) {
        return Companion.atLeast(hVar);
    }

    public final boolean matches(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return matches(h.Companion.parse(version));
    }

    @NotNull
    public String toString() {
        h hVar = this.f45181a;
        if (hVar == null) {
            h hVar2 = this.f45182b;
            if (hVar2 == null) {
                return "any version";
            }
            return hVar2 + " or lower";
        }
        h hVar3 = this.f45182b;
        if (hVar3 == null) {
            return hVar + " or higher";
        }
        return "between " + hVar + " and " + hVar3;
    }

    public final boolean matches(@NotNull h version) {
        Intrinsics.checkNotNullParameter(version, "version");
        h hVar = this.f45181a;
        if (hVar != null && hVar.compareTo(version) > 0) {
            return false;
        }
        h hVar2 = this.f45182b;
        return hVar2 == null || hVar2.compareTo(version) >= 0;
    }
}
