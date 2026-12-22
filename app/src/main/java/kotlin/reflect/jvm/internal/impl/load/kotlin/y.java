package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.core.view.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.apache.commons.sudcompress.archivers.zip.UnixStat;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    @NotNull
    public static final y CLASS_DECLARATION;

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public static final y DEFAULT;

    @NotNull
    public static final y DEFAULT_UAST;

    @NotNull
    public static final y GENERIC_ARGUMENT;

    @NotNull
    public static final y GENERIC_ARGUMENT_UAST;

    @NotNull
    public static final y RETURN_TYPE_BOXED;

    @NotNull
    public static final y SUPER_TYPE;

    @NotNull
    public static final y SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;

    @NotNull
    public static final y VALUE_FOR_ANNOTATION;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f31467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f31469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y f31470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f31471j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        y yVar = new y(z10, z11, z12, z13, z14, null, false, null, null, z15, 1023, null);
        GENERIC_ARGUMENT = yVar;
        y yVar2 = new y(false, false, z15, false, false, null, false, null, null, true, UnixStat.DEFAULT_LINK_PERM, null);
        GENERIC_ARGUMENT_UAST = yVar2;
        RETURN_TYPE_BOXED = new y(false, true, false, false, false, null, false, null, null, false, a1.TYPE_GRABBING, null);
        DEFAULT = new y(z10, z11, z12, z13, z14, yVar, false, null, null, z15, 988, null);
        DEFAULT_UAST = new y(false, false, z15, false, false, yVar2, false, null, null, true, 476, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z16 = false;
        y yVar3 = null;
        y yVar4 = null;
        CLASS_DECLARATION = new y(z10, true, z12, z13, z14, yVar, z16, yVar3, yVar4, z15, 988, defaultConstructorMarker);
        boolean z17 = false;
        boolean z18 = true;
        SUPER_TYPE = new y(z10, z17, z12, z18, z14, yVar, z16, yVar3, yVar4, z15, 983, defaultConstructorMarker);
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new y(z10, z17, z12, z18, z14, yVar, z16, yVar3, yVar4, z15, 919, defaultConstructorMarker);
        VALUE_FOR_ANNOTATION = new y(z10, z17, true, false, z14, yVar, z16, yVar3, yVar4, z15, 984, defaultConstructorMarker);
    }

    public y() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.f31468g;
    }

    public final boolean getMapTypeAliases() {
        return this.f31471j;
    }

    public final boolean getNeedInlineClassWrapping() {
        return this.f31463b;
    }

    public final boolean getNeedPrimitiveBoxing() {
        return this.f31462a;
    }

    public final boolean isForAnnotationParameter() {
        return this.f31464c;
    }

    @NotNull
    public final y toGenericArgumentMode(@NotNull Variance effectiveVariance, boolean z10) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        if (!z10 || !this.f31464c) {
            int i10 = b.$EnumSwitchMapping$0[effectiveVariance.ordinal()];
            if (i10 == 1) {
                y yVar = this.f31469h;
                if (yVar != null) {
                    return yVar;
                }
            } else if (i10 != 2) {
                y yVar2 = this.f31467f;
                if (yVar2 != null) {
                    return yVar2;
                }
            } else {
                y yVar3 = this.f31470i;
                if (yVar3 != null) {
                    return yVar3;
                }
            }
        }
        return this;
    }

    @NotNull
    public final y wrapInlineClassesMode() {
        return new y(this.f31462a, true, this.f31464c, this.f31465d, this.f31466e, this.f31467f, this.f31468g, this.f31469h, this.f31470i, false, 512, null);
    }

    public y(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, y yVar, boolean z15, y yVar2, y yVar3, boolean z16) {
        this.f31462a = z10;
        this.f31463b = z11;
        this.f31464c = z12;
        this.f31465d = z13;
        this.f31466e = z14;
        this.f31467f = yVar;
        this.f31468g = z15;
        this.f31469h = yVar2;
        this.f31470i = yVar3;
        this.f31471j = z16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ y(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, y yVar, boolean z15, y yVar2, y yVar3, boolean z16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i10 & 1) != 0 ? true : z10;
        z11 = (i10 & 2) != 0 ? true : z11;
        z12 = (i10 & 4) != 0 ? false : z12;
        z13 = (i10 & 8) != 0 ? false : z13;
        z14 = (i10 & 16) != 0 ? false : z14;
        yVar = (i10 & 32) != 0 ? null : yVar;
        this(z10, z11, z12, z13, z14, yVar, (i10 & 64) != 0 ? true : z15, (i10 & 128) != 0 ? yVar : yVar2, (i10 & 256) != 0 ? yVar : yVar3, (i10 & 512) != 0 ? false : z16);
    }
}
