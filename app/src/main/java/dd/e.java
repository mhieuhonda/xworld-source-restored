package dd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f24141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f24143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f24144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f24145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f24146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f24148m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f24149n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f24150o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f24151p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ClassDiscriminatorMode f24152q;

    public e() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null);
    }

    public final boolean getAllowComments() {
        return this.f24151p;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.f24146k;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.f24139d;
    }

    public final boolean getAllowTrailingComma() {
        return this.f24150o;
    }

    @NotNull
    public final String getClassDiscriminator() {
        return this.f24145j;
    }

    @NotNull
    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.f24152q;
    }

    public final boolean getCoerceInputValues() {
        return this.f24143h;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.f24149n;
    }

    public final boolean getEncodeDefaults() {
        return this.f24136a;
    }

    public final boolean getExplicitNulls() {
        return this.f24141f;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.f24137b;
    }

    public final w getNamingStrategy() {
        return this.f24148m;
    }

    public final boolean getPrettyPrint() {
        return this.f24140e;
    }

    @NotNull
    public final String getPrettyPrintIndent() {
        return this.f24142g;
    }

    public final boolean getUseAlternativeNames() {
        return this.f24147l;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.f24144i;
    }

    public final boolean isLenient() {
        return this.f24138c;
    }

    public final void setClassDiscriminatorMode(@NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "<set-?>");
        this.f24152q = classDiscriminatorMode;
    }

    @NotNull
    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f24136a + ", ignoreUnknownKeys=" + this.f24137b + ", isLenient=" + this.f24138c + ", allowStructuredMapKeys=" + this.f24139d + ", prettyPrint=" + this.f24140e + ", explicitNulls=" + this.f24141f + ", prettyPrintIndent='" + this.f24142g + "', coerceInputValues=" + this.f24143h + ", useArrayPolymorphism=" + this.f24144i + ", classDiscriminator='" + this.f24145j + "', allowSpecialFloatingPointValues=" + this.f24146k + ", useAlternativeNames=" + this.f24147l + ", namingStrategy=" + this.f24148m + ", decodeEnumsCaseInsensitive=" + this.f24149n + ", allowTrailingComma=" + this.f24150o + ", allowComments=" + this.f24151p + ", classDiscriminatorMode=" + this.f24152q + ')';
    }

    public e(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @NotNull String prettyPrintIndent, boolean z16, boolean z17, @NotNull String classDiscriminator, boolean z18, boolean z19, w wVar, boolean z20, boolean z21, boolean z22, @NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.f24136a = z10;
        this.f24137b = z11;
        this.f24138c = z12;
        this.f24139d = z13;
        this.f24140e = z14;
        this.f24141f = z15;
        this.f24142g = prettyPrintIndent;
        this.f24143h = z16;
        this.f24144i = z17;
        this.f24145j = classDiscriminator;
        this.f24146k = z18;
        this.f24147l = z19;
        this.f24148m = wVar;
        this.f24149n = z20;
        this.f24150o = z21;
        this.f24151p = z22;
        this.f24152q = classDiscriminatorMode;
    }

    public /* synthetic */ e(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, w wVar, boolean z20, boolean z21, boolean z22, ClassDiscriminatorMode classDiscriminatorMode, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? "type" : str2, (i10 & 1024) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : wVar, (i10 & 8192) != 0 ? false : z20, (i10 & 16384) != 0 ? false : z21, (i10 & 32768) != 0 ? false : z22, (i10 & 65536) != 0 ? ClassDiscriminatorMode.POLYMORPHIC : classDiscriminatorMode);
    }

    public static /* synthetic */ void getAllowComments$annotations() {
    }

    public static /* synthetic */ void getAllowTrailingComma$annotations() {
    }

    public static /* synthetic */ void getClassDiscriminatorMode$annotations() {
    }

    public static /* synthetic */ void getDecodeEnumsCaseInsensitive$annotations() {
    }

    public static /* synthetic */ void getNamingStrategy$annotations() {
    }

    public static /* synthetic */ void getPrettyPrintIndent$annotations() {
    }
}
