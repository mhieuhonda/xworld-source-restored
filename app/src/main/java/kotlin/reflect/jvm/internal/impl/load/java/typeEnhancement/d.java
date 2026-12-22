package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f31311e = new d(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NullabilityQualifier f31312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutabilityQualifier f31313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31315d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d getNONE() {
            return d.f31311e;
        }

        public a() {
        }
    }

    public d(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z10, boolean z11) {
        this.f31312a = nullabilityQualifier;
        this.f31313b = mutabilityQualifier;
        this.f31314c = z10;
        this.f31315d = z11;
    }

    public final boolean getDefinitelyNotNull() {
        return this.f31314c;
    }

    public final MutabilityQualifier getMutability() {
        return this.f31313b;
    }

    public final NullabilityQualifier getNullability() {
        return this.f31312a;
    }

    public final boolean isNullabilityQualifierForWarning() {
        return this.f31315d;
    }

    public /* synthetic */ d(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z10, (i10 & 8) != 0 ? false : z11);
    }
}
