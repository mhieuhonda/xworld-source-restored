package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10052u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10053v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10054w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.compose.ui.graphics.n5 f10055x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10056y;

    public /* synthetic */ o1(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.n5 n5Var, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, i11, i12, i13, i14, i15, f10, f11, f12, f13, f14, i16, i17, f15, f16, f17, f18, f19, f20, z10, z11, f21, n5Var, i18);
    }

    /* JADX INFO: renamed from: copy-fuCbV5c$default, reason: not valid java name */
    public static /* synthetic */ o1 m3222copyfuCbV5c$default(o1 o1Var, long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.n5 n5Var, int i18, int i19, Object obj) {
        int i20;
        androidx.compose.ui.graphics.n5 n5Var2;
        long j11 = (i19 & 1) != 0 ? o1Var.f10032a : j10;
        int i21 = (i19 & 2) != 0 ? o1Var.f10033b : i10;
        int i22 = (i19 & 4) != 0 ? o1Var.f10034c : i11;
        int i23 = (i19 & 8) != 0 ? o1Var.f10035d : i12;
        int i24 = (i19 & 16) != 0 ? o1Var.f10036e : i13;
        int i25 = (i19 & 32) != 0 ? o1Var.f10037f : i14;
        int i26 = (i19 & 64) != 0 ? o1Var.f10038g : i15;
        float f22 = (i19 & 128) != 0 ? o1Var.f10039h : f10;
        float f23 = (i19 & 256) != 0 ? o1Var.f10040i : f11;
        float f24 = (i19 & 512) != 0 ? o1Var.f10041j : f12;
        float f25 = (i19 & 1024) != 0 ? o1Var.f10042k : f13;
        float f26 = (i19 & 2048) != 0 ? o1Var.f10043l : f14;
        int i27 = (i19 & 4096) != 0 ? o1Var.f10044m : i16;
        long j12 = j11;
        int i28 = (i19 & 8192) != 0 ? o1Var.f10045n : i17;
        float f27 = (i19 & 16384) != 0 ? o1Var.f10046o : f15;
        float f28 = (i19 & 32768) != 0 ? o1Var.f10047p : f16;
        float f29 = (i19 & 65536) != 0 ? o1Var.f10048q : f17;
        float f30 = (i19 & 131072) != 0 ? o1Var.f10049r : f18;
        float f31 = (i19 & 262144) != 0 ? o1Var.f10050s : f19;
        float f32 = (i19 & 524288) != 0 ? o1Var.f10051t : f20;
        boolean z12 = (i19 & 1048576) != 0 ? o1Var.f10052u : z10;
        boolean z13 = (i19 & 2097152) != 0 ? o1Var.f10053v : z11;
        float f33 = (i19 & androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED) != 0 ? o1Var.f10054w : f21;
        androidx.compose.ui.graphics.n5 n5Var3 = (i19 & 8388608) != 0 ? o1Var.f10055x : n5Var;
        if ((i19 & 16777216) != 0) {
            n5Var2 = n5Var3;
            i20 = o1Var.f10056y;
        } else {
            i20 = i18;
            n5Var2 = n5Var3;
        }
        return o1Var.m3224copyfuCbV5c(j12, i21, i22, i23, i24, i25, i26, f22, f23, f24, f25, f26, i27, i28, f27, f28, f29, f30, f31, f32, z12, z13, f33, n5Var2, i20);
    }

    public final long component1() {
        return this.f10032a;
    }

    public final float component10() {
        return this.f10041j;
    }

    public final float component11() {
        return this.f10042k;
    }

    public final float component12() {
        return this.f10043l;
    }

    public final int component13() {
        return this.f10044m;
    }

    public final int component14() {
        return this.f10045n;
    }

    public final float component15() {
        return this.f10046o;
    }

    public final float component16() {
        return this.f10047p;
    }

    public final float component17() {
        return this.f10048q;
    }

    public final float component18() {
        return this.f10049r;
    }

    public final float component19() {
        return this.f10050s;
    }

    public final int component2() {
        return this.f10033b;
    }

    public final float component20() {
        return this.f10051t;
    }

    public final boolean component21() {
        return this.f10052u;
    }

    public final boolean component22() {
        return this.f10053v;
    }

    public final float component23() {
        return this.f10054w;
    }

    public final androidx.compose.ui.graphics.n5 component24() {
        return this.f10055x;
    }

    /* JADX INFO: renamed from: component25--NrFUSI, reason: not valid java name */
    public final int m3223component25NrFUSI() {
        return this.f10056y;
    }

    public final int component3() {
        return this.f10034c;
    }

    public final int component4() {
        return this.f10035d;
    }

    public final int component5() {
        return this.f10036e;
    }

    public final int component6() {
        return this.f10037f;
    }

    public final int component7() {
        return this.f10038g;
    }

    public final float component8() {
        return this.f10039h;
    }

    public final float component9() {
        return this.f10040i;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-fuCbV5c, reason: not valid java name */
    public final o1 m3224copyfuCbV5c(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.n5 n5Var, int i18) {
        return new o1(j10, i10, i11, i12, i13, i14, i15, f10, f11, f12, f13, f14, i16, i17, f15, f16, f17, f18, f19, f20, z10, z11, f21, n5Var, i18, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return this.f10032a == o1Var.f10032a && this.f10033b == o1Var.f10033b && this.f10034c == o1Var.f10034c && this.f10035d == o1Var.f10035d && this.f10036e == o1Var.f10036e && this.f10037f == o1Var.f10037f && this.f10038g == o1Var.f10038g && Float.compare(this.f10039h, o1Var.f10039h) == 0 && Float.compare(this.f10040i, o1Var.f10040i) == 0 && Float.compare(this.f10041j, o1Var.f10041j) == 0 && Float.compare(this.f10042k, o1Var.f10042k) == 0 && Float.compare(this.f10043l, o1Var.f10043l) == 0 && this.f10044m == o1Var.f10044m && this.f10045n == o1Var.f10045n && Float.compare(this.f10046o, o1Var.f10046o) == 0 && Float.compare(this.f10047p, o1Var.f10047p) == 0 && Float.compare(this.f10048q, o1Var.f10048q) == 0 && Float.compare(this.f10049r, o1Var.f10049r) == 0 && Float.compare(this.f10050s, o1Var.f10050s) == 0 && Float.compare(this.f10051t, o1Var.f10051t) == 0 && this.f10052u == o1Var.f10052u && this.f10053v == o1Var.f10053v && Float.compare(this.f10054w, o1Var.f10054w) == 0 && Intrinsics.areEqual(this.f10055x, o1Var.f10055x) && androidx.compose.ui.graphics.g4.m2488equalsimpl0(this.f10056y, o1Var.f10056y);
    }

    public final float getAlpha() {
        return this.f10054w;
    }

    public final int getAmbientShadowColor() {
        return this.f10044m;
    }

    public final int getBottom() {
        return this.f10036e;
    }

    public final float getCameraDistance() {
        return this.f10049r;
    }

    public final boolean getClipToBounds() {
        return this.f10053v;
    }

    public final boolean getClipToOutline() {
        return this.f10052u;
    }

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    public final int m3225getCompositingStrategyNrFUSI() {
        return this.f10056y;
    }

    public final float getElevation() {
        return this.f10043l;
    }

    public final int getHeight() {
        return this.f10038g;
    }

    public final int getLeft() {
        return this.f10033b;
    }

    public final float getPivotX() {
        return this.f10050s;
    }

    public final float getPivotY() {
        return this.f10051t;
    }

    public final androidx.compose.ui.graphics.n5 getRenderEffect() {
        return this.f10055x;
    }

    public final int getRight() {
        return this.f10035d;
    }

    public final float getRotationX() {
        return this.f10047p;
    }

    public final float getRotationY() {
        return this.f10048q;
    }

    public final float getRotationZ() {
        return this.f10046o;
    }

    public final float getScaleX() {
        return this.f10039h;
    }

    public final float getScaleY() {
        return this.f10040i;
    }

    public final int getSpotShadowColor() {
        return this.f10045n;
    }

    public final int getTop() {
        return this.f10034c;
    }

    public final float getTranslationX() {
        return this.f10041j;
    }

    public final float getTranslationY() {
        return this.f10042k;
    }

    public final long getUniqueId() {
        return this.f10032a;
    }

    public final int getWidth() {
        return this.f10037f;
    }

    public int hashCode() {
        int iA = ((((((((((((((((((((((((((((((((((((((((((((a2.k.a(this.f10032a) * 31) + this.f10033b) * 31) + this.f10034c) * 31) + this.f10035d) * 31) + this.f10036e) * 31) + this.f10037f) * 31) + this.f10038g) * 31) + Float.floatToIntBits(this.f10039h)) * 31) + Float.floatToIntBits(this.f10040i)) * 31) + Float.floatToIntBits(this.f10041j)) * 31) + Float.floatToIntBits(this.f10042k)) * 31) + Float.floatToIntBits(this.f10043l)) * 31) + this.f10044m) * 31) + this.f10045n) * 31) + Float.floatToIntBits(this.f10046o)) * 31) + Float.floatToIntBits(this.f10047p)) * 31) + Float.floatToIntBits(this.f10048q)) * 31) + Float.floatToIntBits(this.f10049r)) * 31) + Float.floatToIntBits(this.f10050s)) * 31) + Float.floatToIntBits(this.f10051t)) * 31) + androidx.compose.animation.f.a(this.f10052u)) * 31) + androidx.compose.animation.f.a(this.f10053v)) * 31) + Float.floatToIntBits(this.f10054w)) * 31;
        androidx.compose.ui.graphics.n5 n5Var = this.f10055x;
        return ((iA + (n5Var == null ? 0 : n5Var.hashCode())) * 31) + androidx.compose.ui.graphics.g4.m2489hashCodeimpl(this.f10056y);
    }

    public final void setAlpha(float f10) {
        this.f10054w = f10;
    }

    public final void setAmbientShadowColor(int i10) {
        this.f10044m = i10;
    }

    public final void setCameraDistance(float f10) {
        this.f10049r = f10;
    }

    public final void setClipToBounds(boolean z10) {
        this.f10053v = z10;
    }

    public final void setClipToOutline(boolean z10) {
        this.f10052u = z10;
    }

    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
    public final void m3226setCompositingStrategyaDBOjCE(int i10) {
        this.f10056y = i10;
    }

    public final void setElevation(float f10) {
        this.f10043l = f10;
    }

    public final void setPivotX(float f10) {
        this.f10050s = f10;
    }

    public final void setPivotY(float f10) {
        this.f10051t = f10;
    }

    public final void setRenderEffect(androidx.compose.ui.graphics.n5 n5Var) {
        this.f10055x = n5Var;
    }

    public final void setRotationX(float f10) {
        this.f10047p = f10;
    }

    public final void setRotationY(float f10) {
        this.f10048q = f10;
    }

    public final void setRotationZ(float f10) {
        this.f10046o = f10;
    }

    public final void setScaleX(float f10) {
        this.f10039h = f10;
    }

    public final void setScaleY(float f10) {
        this.f10040i = f10;
    }

    public final void setSpotShadowColor(int i10) {
        this.f10045n = i10;
    }

    public final void setTranslationX(float f10) {
        this.f10041j = f10;
    }

    public final void setTranslationY(float f10) {
        this.f10042k = f10;
    }

    @NotNull
    public String toString() {
        return "DeviceRenderNodeData(uniqueId=" + this.f10032a + ", left=" + this.f10033b + ", top=" + this.f10034c + ", right=" + this.f10035d + ", bottom=" + this.f10036e + ", width=" + this.f10037f + ", height=" + this.f10038g + ", scaleX=" + this.f10039h + ", scaleY=" + this.f10040i + ", translationX=" + this.f10041j + ", translationY=" + this.f10042k + ", elevation=" + this.f10043l + ", ambientShadowColor=" + this.f10044m + ", spotShadowColor=" + this.f10045n + ", rotationZ=" + this.f10046o + ", rotationX=" + this.f10047p + ", rotationY=" + this.f10048q + ", cameraDistance=" + this.f10049r + ", pivotX=" + this.f10050s + ", pivotY=" + this.f10051t + ", clipToOutline=" + this.f10052u + ", clipToBounds=" + this.f10053v + ", alpha=" + this.f10054w + ", renderEffect=" + this.f10055x + ", compositingStrategy=" + ((Object) androidx.compose.ui.graphics.g4.m2490toStringimpl(this.f10056y)) + ')';
    }

    public o1(long j10, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, float f12, float f13, float f14, int i16, int i17, float f15, float f16, float f17, float f18, float f19, float f20, boolean z10, boolean z11, float f21, androidx.compose.ui.graphics.n5 n5Var, int i18) {
        this.f10032a = j10;
        this.f10033b = i10;
        this.f10034c = i11;
        this.f10035d = i12;
        this.f10036e = i13;
        this.f10037f = i14;
        this.f10038g = i15;
        this.f10039h = f10;
        this.f10040i = f11;
        this.f10041j = f12;
        this.f10042k = f13;
        this.f10043l = f14;
        this.f10044m = i16;
        this.f10045n = i17;
        this.f10046o = f15;
        this.f10047p = f16;
        this.f10048q = f17;
        this.f10049r = f18;
        this.f10050s = f19;
        this.f10051t = f20;
        this.f10052u = z10;
        this.f10053v = z11;
        this.f10054w = f21;
        this.f10055x = n5Var;
        this.f10056y = i18;
    }
}
