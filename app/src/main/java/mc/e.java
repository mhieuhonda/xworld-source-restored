package mc;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends kc.a {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final e INSTANCE;

    @NotNull
    public static final e INSTANCE_NEXT;

    @NotNull
    public static final e INVALID_VERSION;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33119f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    static {
        e eVar = new e(1, 8, 0);
        INSTANCE = eVar;
        INSTANCE_NEXT = eVar.next();
        INVALID_VERSION = new e(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull int[] versionArray, boolean z10) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.checkNotNullParameter(versionArray, "versionArray");
        this.f33119f = z10;
    }

    public final boolean a(e eVar) {
        if ((getMajor() == 1 && getMinor() == 0) || getMajor() == 0) {
            return false;
        }
        return !b(eVar);
    }

    public final boolean b(e eVar) {
        if (getMajor() > eVar.getMajor()) {
            return true;
        }
        return getMajor() >= eVar.getMajor() && getMinor() > eVar.getMinor();
    }

    public final boolean isCompatible(@NotNull e metadataVersionFromLanguageVersion) {
        Intrinsics.checkNotNullParameter(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (getMajor() == 2 && getMinor() == 0) {
            e eVar = INSTANCE;
            if (eVar.getMajor() == 1 && eVar.getMinor() == 8) {
                return true;
            }
        }
        return a(metadataVersionFromLanguageVersion.lastSupportedVersionWithThisLanguageVersion(this.f33119f));
    }

    public final boolean isStrictSemantics() {
        return this.f33119f;
    }

    @NotNull
    public final e lastSupportedVersionWithThisLanguageVersion(boolean z10) {
        e eVar = z10 ? INSTANCE : INSTANCE_NEXT;
        return eVar.b(this) ? eVar : this;
    }

    @NotNull
    public final e next() {
        return (getMajor() == 1 && getMinor() == 9) ? new e(2, 0, 0) : new e(getMajor(), getMinor() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@NotNull int... numbers) {
        this(numbers, false);
        Intrinsics.checkNotNullParameter(numbers, "numbers");
    }
}
