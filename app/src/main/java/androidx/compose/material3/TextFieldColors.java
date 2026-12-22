package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.ui.graphics.b2;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldColors {
    public static final int $stable = 0;
    public final long A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final long f7219B;
    public final long C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final long f7220D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final long f7221E;
    public final long F;
    public final long G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final long f7222H;
    public final long I;
    public final long J;
    public final long K;
    public final long L;
    public final long M;
    public final long N;
    public final long O;
    public final long P;
    public final long Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f7231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.foundation.text.selection.c0 f7233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f7235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f7236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f7237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f7238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f7239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f7240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f7241s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f7242t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f7243u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f7244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f7245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f7246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f7247y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long f7248z;

    public /* synthetic */ TextFieldColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.c0 c0Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, c0Var, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51);
    }

    public static final boolean a(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean b(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean c(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: copy-ejIjP34$default, reason: not valid java name */
    public static /* synthetic */ TextFieldColors m1432copyejIjP34$default(TextFieldColors textFieldColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.c0 c0Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, int i10, int i11, Object obj) {
        long j52;
        long j53;
        long j54 = (i10 & 1) != 0 ? textFieldColors.f7223a : j10;
        long j55 = (i10 & 2) != 0 ? textFieldColors.f7224b : j11;
        long j56 = (i10 & 4) != 0 ? textFieldColors.f7225c : j12;
        long j57 = (i10 & 8) != 0 ? textFieldColors.f7226d : j13;
        long j58 = (i10 & 16) != 0 ? textFieldColors.f7227e : j14;
        long j59 = (i10 & 32) != 0 ? textFieldColors.f7228f : j15;
        if ((i10 & 64) != 0) {
            j52 = j54;
            j53 = textFieldColors.f7229g;
        } else {
            j52 = j54;
            j53 = j16;
        }
        return textFieldColors.m1433copyejIjP34(j52, j55, j56, j57, j58, j59, j53, (i10 & 128) != 0 ? textFieldColors.f7230h : j17, (i10 & 256) != 0 ? textFieldColors.f7231i : j18, (i10 & 512) != 0 ? textFieldColors.f7232j : j19, (i10 & 1024) != 0 ? textFieldColors.f7233k : c0Var, (i10 & 2048) != 0 ? textFieldColors.f7234l : j20, (i10 & 4096) != 0 ? textFieldColors.f7235m : j21, (i10 & 8192) != 0 ? textFieldColors.f7236n : j22, (i10 & 16384) != 0 ? textFieldColors.f7237o : j23, (i10 & 32768) != 0 ? textFieldColors.f7238p : j24, (i10 & 65536) != 0 ? textFieldColors.f7239q : j25, (i10 & 131072) != 0 ? textFieldColors.f7240r : j26, (i10 & 262144) != 0 ? textFieldColors.f7241s : j27, (i10 & 524288) != 0 ? textFieldColors.f7242t : j28, (i10 & 1048576) != 0 ? textFieldColors.f7243u : j29, (i10 & 2097152) != 0 ? textFieldColors.f7244v : j30, (i10 & androidx.core.view.accessibility.b.TYPE_WINDOWS_CHANGED) != 0 ? textFieldColors.f7245w : j31, (i10 & 8388608) != 0 ? textFieldColors.f7246x : j32, (i10 & 16777216) != 0 ? textFieldColors.f7247y : j33, (i10 & MediaHttpDownloader.MAXIMUM_CHUNK_SIZE) != 0 ? textFieldColors.f7248z : j34, (i10 & androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? textFieldColors.A : j35, (i10 & 134217728) != 0 ? textFieldColors.f7219B : j36, (i10 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? textFieldColors.C : j37, (i10 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? textFieldColors.f7220D : j38, (i10 & 1073741824) != 0 ? textFieldColors.f7221E : j39, (i10 & Integer.MIN_VALUE) != 0 ? textFieldColors.F : j40, (i11 & 1) != 0 ? textFieldColors.G : j41, (i11 & 2) != 0 ? textFieldColors.f7222H : j42, (i11 & 4) != 0 ? textFieldColors.I : j43, (i11 & 8) != 0 ? textFieldColors.J : j44, (i11 & 16) != 0 ? textFieldColors.K : j45, (i11 & 32) != 0 ? textFieldColors.L : j46, (i11 & 64) != 0 ? textFieldColors.M : j47, (i11 & 128) != 0 ? textFieldColors.N : j48, (i11 & 256) != 0 ? textFieldColors.O : j49, (i11 & 512) != 0 ? textFieldColors.P : j50, (i11 & 1024) != 0 ? textFieldColors.Q : j51);
    }

    public static final boolean d(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean e(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean f(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean g(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean h(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean i(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    public static final boolean j(androidx.compose.runtime.r3 r3Var) {
        return ((Boolean) r3Var.getValue()).booleanValue();
    }

    @NotNull
    public final androidx.compose.runtime.r3 containerColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(-1921164569);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(-1921164569, i10, -1, "androidx.compose.material3.TextFieldColors.containerColor (TextFieldDefaults.kt:2108)");
        }
        androidx.compose.runtime.r3 r3VarM305animateColorAsStateeuL9pac = androidx.compose.animation.x.m305animateColorAsStateeuL9pac(!z10 ? this.f7229g : z11 ? this.f7230h : a(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7227e : this.f7228f, androidx.compose.animation.core.g.tween$default(150, 0, null, 6, null), null, null, kVar, 48, 12);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarM305animateColorAsStateeuL9pac;
    }

    @NotNull
    /* JADX INFO: renamed from: copy-ejIjP34, reason: not valid java name */
    public final TextFieldColors m1433copyejIjP34(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.c0 c0Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        b2.a aVar = androidx.compose.ui.graphics.b2.Companion;
        return new TextFieldColors(j10 != aVar.m2349getUnspecified0d7_KjU() ? j10 : this.f7223a, j11 != aVar.m2349getUnspecified0d7_KjU() ? j11 : this.f7224b, j12 != aVar.m2349getUnspecified0d7_KjU() ? j12 : this.f7225c, j13 != aVar.m2349getUnspecified0d7_KjU() ? j13 : this.f7226d, j14 != aVar.m2349getUnspecified0d7_KjU() ? j14 : this.f7227e, j15 != aVar.m2349getUnspecified0d7_KjU() ? j15 : this.f7228f, j16 != aVar.m2349getUnspecified0d7_KjU() ? j16 : this.f7229g, j17 != aVar.m2349getUnspecified0d7_KjU() ? j17 : this.f7230h, j18 != aVar.m2349getUnspecified0d7_KjU() ? j18 : this.f7231i, j19 != aVar.m2349getUnspecified0d7_KjU() ? j19 : this.f7232j, takeOrElse$material3_release(c0Var, new Function0<androidx.compose.foundation.text.selection.c0>() { // from class: androidx.compose.material3.TextFieldColors$copy$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final androidx.compose.foundation.text.selection.c0 invoke() {
                return this.this$0.getTextSelectionColors();
            }
        }), j20 != aVar.m2349getUnspecified0d7_KjU() ? j20 : this.f7234l, j21 != aVar.m2349getUnspecified0d7_KjU() ? j21 : this.f7235m, j22 != aVar.m2349getUnspecified0d7_KjU() ? j22 : this.f7236n, j23 != aVar.m2349getUnspecified0d7_KjU() ? j23 : this.f7237o, j24 != aVar.m2349getUnspecified0d7_KjU() ? j24 : this.f7238p, j25 != aVar.m2349getUnspecified0d7_KjU() ? j25 : this.f7239q, j26 != aVar.m2349getUnspecified0d7_KjU() ? j26 : this.f7240r, j27 != aVar.m2349getUnspecified0d7_KjU() ? j27 : this.f7241s, j28 != aVar.m2349getUnspecified0d7_KjU() ? j28 : this.f7242t, j29 != aVar.m2349getUnspecified0d7_KjU() ? j29 : this.f7243u, j30 != aVar.m2349getUnspecified0d7_KjU() ? j30 : this.f7244v, j31 != aVar.m2349getUnspecified0d7_KjU() ? j31 : this.f7245w, j32 != aVar.m2349getUnspecified0d7_KjU() ? j32 : this.f7246x, j33 != aVar.m2349getUnspecified0d7_KjU() ? j33 : this.f7247y, j34 != aVar.m2349getUnspecified0d7_KjU() ? j34 : this.f7248z, j35 != aVar.m2349getUnspecified0d7_KjU() ? j35 : this.A, j36 != aVar.m2349getUnspecified0d7_KjU() ? j36 : this.f7219B, j37 != aVar.m2349getUnspecified0d7_KjU() ? j37 : this.C, j38 != aVar.m2349getUnspecified0d7_KjU() ? j38 : this.f7220D, j39 != aVar.m2349getUnspecified0d7_KjU() ? j39 : this.f7221E, j40 != aVar.m2349getUnspecified0d7_KjU() ? j40 : this.F, j41 != aVar.m2349getUnspecified0d7_KjU() ? j41 : this.G, j42 != aVar.m2349getUnspecified0d7_KjU() ? j42 : this.f7222H, j43 != aVar.m2349getUnspecified0d7_KjU() ? j43 : this.I, j44 != aVar.m2349getUnspecified0d7_KjU() ? j44 : this.J, j45 != aVar.m2349getUnspecified0d7_KjU() ? j45 : this.K, j46 != aVar.m2349getUnspecified0d7_KjU() ? j46 : this.L, j47 != aVar.m2349getUnspecified0d7_KjU() ? j47 : this.M, j48 != aVar.m2349getUnspecified0d7_KjU() ? j48 : this.N, j49 != aVar.m2349getUnspecified0d7_KjU() ? j49 : this.O, j50 != aVar.m2349getUnspecified0d7_KjU() ? j50 : this.P, j51 != aVar.m2349getUnspecified0d7_KjU() ? j51 : this.Q, null);
    }

    @NotNull
    public final androidx.compose.runtime.r3 cursorColor$material3_release(boolean z10, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(-1885422187);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(-1885422187, i10, -1, "androidx.compose.material3.TextFieldColors.cursorColor (TextFieldDefaults.kt:2269)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(z10 ? this.f7232j : this.f7231i), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TextFieldColors)) {
            return false;
        }
        TextFieldColors textFieldColors = (TextFieldColors) obj;
        return androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7223a, textFieldColors.f7223a) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7224b, textFieldColors.f7224b) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7225c, textFieldColors.f7225c) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7226d, textFieldColors.f7226d) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7227e, textFieldColors.f7227e) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7228f, textFieldColors.f7228f) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7229g, textFieldColors.f7229g) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7230h, textFieldColors.f7230h) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7231i, textFieldColors.f7231i) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7232j, textFieldColors.f7232j) && Intrinsics.areEqual(this.f7233k, textFieldColors.f7233k) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7234l, textFieldColors.f7234l) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7235m, textFieldColors.f7235m) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7236n, textFieldColors.f7236n) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7237o, textFieldColors.f7237o) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7238p, textFieldColors.f7238p) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7239q, textFieldColors.f7239q) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7240r, textFieldColors.f7240r) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7241s, textFieldColors.f7241s) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7242t, textFieldColors.f7242t) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7243u, textFieldColors.f7243u) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7244v, textFieldColors.f7244v) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7245w, textFieldColors.f7245w) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7246x, textFieldColors.f7246x) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7247y, textFieldColors.f7247y) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7248z, textFieldColors.f7248z) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.A, textFieldColors.A) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7219B, textFieldColors.f7219B) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.C, textFieldColors.C) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7220D, textFieldColors.f7220D) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7221E, textFieldColors.f7221E) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.F, textFieldColors.F) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.G, textFieldColors.G) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.f7222H, textFieldColors.f7222H) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.I, textFieldColors.I) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.J, textFieldColors.J) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.K, textFieldColors.K) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.L, textFieldColors.L) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.M, textFieldColors.M) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.N, textFieldColors.N) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.O, textFieldColors.O) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.P, textFieldColors.P) && androidx.compose.ui.graphics.b2.m2314equalsimpl0(this.Q, textFieldColors.Q);
    }

    /* JADX INFO: renamed from: getCursorColor-0d7_KjU, reason: not valid java name */
    public final long m1434getCursorColor0d7_KjU() {
        return this.f7231i;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1435getDisabledContainerColor0d7_KjU() {
        return this.f7229g;
    }

    /* JADX INFO: renamed from: getDisabledIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1436getDisabledIndicatorColor0d7_KjU() {
        return this.f7236n;
    }

    /* JADX INFO: renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1437getDisabledLabelColor0d7_KjU() {
        return this.f7248z;
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1438getDisabledLeadingIconColor0d7_KjU() {
        return this.f7240r;
    }

    /* JADX INFO: renamed from: getDisabledPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1439getDisabledPlaceholderColor0d7_KjU() {
        return this.f7220D;
    }

    /* JADX INFO: renamed from: getDisabledPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1440getDisabledPrefixColor0d7_KjU() {
        return this.L;
    }

    /* JADX INFO: renamed from: getDisabledSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1441getDisabledSuffixColor0d7_KjU() {
        return this.P;
    }

    /* JADX INFO: renamed from: getDisabledSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1442getDisabledSupportingTextColor0d7_KjU() {
        return this.f7222H;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m1443getDisabledTextColor0d7_KjU() {
        return this.f7225c;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1444getDisabledTrailingIconColor0d7_KjU() {
        return this.f7244v;
    }

    /* JADX INFO: renamed from: getErrorContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1445getErrorContainerColor0d7_KjU() {
        return this.f7230h;
    }

    /* JADX INFO: renamed from: getErrorCursorColor-0d7_KjU, reason: not valid java name */
    public final long m1446getErrorCursorColor0d7_KjU() {
        return this.f7232j;
    }

    /* JADX INFO: renamed from: getErrorIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1447getErrorIndicatorColor0d7_KjU() {
        return this.f7237o;
    }

    /* JADX INFO: renamed from: getErrorLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1448getErrorLabelColor0d7_KjU() {
        return this.A;
    }

    /* JADX INFO: renamed from: getErrorLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1449getErrorLeadingIconColor0d7_KjU() {
        return this.f7241s;
    }

    /* JADX INFO: renamed from: getErrorPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1450getErrorPlaceholderColor0d7_KjU() {
        return this.f7221E;
    }

    /* JADX INFO: renamed from: getErrorPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1451getErrorPrefixColor0d7_KjU() {
        return this.M;
    }

    /* JADX INFO: renamed from: getErrorSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1452getErrorSuffixColor0d7_KjU() {
        return this.Q;
    }

    /* JADX INFO: renamed from: getErrorSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1453getErrorSupportingTextColor0d7_KjU() {
        return this.I;
    }

    /* JADX INFO: renamed from: getErrorTextColor-0d7_KjU, reason: not valid java name */
    public final long m1454getErrorTextColor0d7_KjU() {
        return this.f7226d;
    }

    /* JADX INFO: renamed from: getErrorTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1455getErrorTrailingIconColor0d7_KjU() {
        return this.f7245w;
    }

    /* JADX INFO: renamed from: getFocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1456getFocusedContainerColor0d7_KjU() {
        return this.f7227e;
    }

    /* JADX INFO: renamed from: getFocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1457getFocusedIndicatorColor0d7_KjU() {
        return this.f7234l;
    }

    /* JADX INFO: renamed from: getFocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1458getFocusedLabelColor0d7_KjU() {
        return this.f7246x;
    }

    /* JADX INFO: renamed from: getFocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1459getFocusedLeadingIconColor0d7_KjU() {
        return this.f7238p;
    }

    /* JADX INFO: renamed from: getFocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1460getFocusedPlaceholderColor0d7_KjU() {
        return this.f7219B;
    }

    /* JADX INFO: renamed from: getFocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1461getFocusedPrefixColor0d7_KjU() {
        return this.J;
    }

    /* JADX INFO: renamed from: getFocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1462getFocusedSuffixColor0d7_KjU() {
        return this.N;
    }

    /* JADX INFO: renamed from: getFocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1463getFocusedSupportingTextColor0d7_KjU() {
        return this.F;
    }

    /* JADX INFO: renamed from: getFocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m1464getFocusedTextColor0d7_KjU() {
        return this.f7223a;
    }

    /* JADX INFO: renamed from: getFocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1465getFocusedTrailingIconColor0d7_KjU() {
        return this.f7242t;
    }

    @NotNull
    public final androidx.compose.foundation.text.selection.c0 getSelectionColors(androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(997785083);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(997785083, i10, -1, "androidx.compose.material3.TextFieldColors.<get-selectionColors> (TextFieldDefaults.kt:2277)");
        }
        androidx.compose.foundation.text.selection.c0 c0Var = this.f7233k;
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return c0Var;
    }

    @NotNull
    public final androidx.compose.foundation.text.selection.c0 getTextSelectionColors() {
        return this.f7233k;
    }

    /* JADX INFO: renamed from: getUnfocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1466getUnfocusedContainerColor0d7_KjU() {
        return this.f7228f;
    }

    /* JADX INFO: renamed from: getUnfocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1467getUnfocusedIndicatorColor0d7_KjU() {
        return this.f7235m;
    }

    /* JADX INFO: renamed from: getUnfocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1468getUnfocusedLabelColor0d7_KjU() {
        return this.f7247y;
    }

    /* JADX INFO: renamed from: getUnfocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1469getUnfocusedLeadingIconColor0d7_KjU() {
        return this.f7239q;
    }

    /* JADX INFO: renamed from: getUnfocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1470getUnfocusedPlaceholderColor0d7_KjU() {
        return this.C;
    }

    /* JADX INFO: renamed from: getUnfocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1471getUnfocusedPrefixColor0d7_KjU() {
        return this.K;
    }

    /* JADX INFO: renamed from: getUnfocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1472getUnfocusedSuffixColor0d7_KjU() {
        return this.O;
    }

    /* JADX INFO: renamed from: getUnfocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1473getUnfocusedSupportingTextColor0d7_KjU() {
        return this.G;
    }

    /* JADX INFO: renamed from: getUnfocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m1474getUnfocusedTextColor0d7_KjU() {
        return this.f7224b;
    }

    /* JADX INFO: renamed from: getUnfocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1475getUnfocusedTrailingIconColor0d7_KjU() {
        return this.f7243u;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7223a) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7224b)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7225c)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7226d)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7227e)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7228f)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7229g)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7230h)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7231i)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7232j)) * 31) + this.f7233k.hashCode()) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7234l)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7235m)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7236n)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7237o)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7238p)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7239q)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7240r)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7241s)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7242t)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7243u)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7244v)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7245w)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7246x)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7247y)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7248z)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.A)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7219B)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.C)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7220D)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7221E)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.F)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.G)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.f7222H)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.I)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.J)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.K)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.L)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.M)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.N)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.O)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.P)) * 31) + androidx.compose.ui.graphics.b2.m2320hashCodeimpl(this.Q);
    }

    @NotNull
    public final androidx.compose.runtime.r3 indicatorColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        androidx.compose.runtime.k kVar2;
        androidx.compose.runtime.r3 r3VarRememberUpdatedState;
        kVar.startReplaceableGroup(-1877482635);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(-1877482635, i10, -1, "androidx.compose.material3.TextFieldColors.indicatorColor (TextFieldDefaults.kt:2079)");
        }
        long j10 = !z10 ? this.f7236n : z11 ? this.f7237o : b(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7234l : this.f7235m;
        if (z10) {
            kVar.startReplaceableGroup(715804770);
            kVar2 = kVar;
            r3VarRememberUpdatedState = androidx.compose.animation.x.m305animateColorAsStateeuL9pac(j10, androidx.compose.animation.core.g.tween$default(150, 0, null, 6, null), null, null, kVar2, 48, 12);
            kVar2.endReplaceableGroup();
        } else {
            kVar2 = kVar;
            kVar2.startReplaceableGroup(715804875);
            r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(j10), kVar2, 0);
            kVar2.endReplaceableGroup();
        }
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar2.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 labelColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(1167161306);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(1167161306, i10, -1, "androidx.compose.material3.TextFieldColors.labelColor (TextFieldDefaults.kt:2158)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7248z : z11 ? this.A : c(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7246x : this.f7247y), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 leadingIconColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(925127045);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(925127045, i10, -1, "androidx.compose.material3.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:2027)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7240r : z11 ? this.f7241s : d(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7238p : this.f7239q), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 placeholderColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(653850713);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(653850713, i10, -1, "androidx.compose.material3.TextFieldColors.placeholderColor (TextFieldDefaults.kt:2133)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7220D : z11 ? this.f7221E : e(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7219B : this.C), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 prefixColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(129569364);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(129569364, i10, -1, "androidx.compose.material3.TextFieldColors.prefixColor (TextFieldDefaults.kt:2226)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.L : z11 ? this.M : f(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.J : this.K), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 suffixColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(1575329427);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(1575329427, i10, -1, "androidx.compose.material3.TextFieldColors.suffixColor (TextFieldDefaults.kt:2251)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.P : z11 ? this.Q : g(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.N : this.O), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 supportingTextColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(1464709698);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(1464709698, i10, -1, "androidx.compose.material3.TextFieldColors.supportingTextColor (TextFieldDefaults.kt:2200)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7222H : z11 ? this.I : h(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.F : this.G), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.foundation.text.selection.c0 takeOrElse$material3_release(androidx.compose.foundation.text.selection.c0 c0Var, @NotNull Function0<androidx.compose.foundation.text.selection.c0> function0) {
        return c0Var == null ? function0.invoke() : c0Var;
    }

    @NotNull
    public final androidx.compose.runtime.r3 textColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(68412911);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(68412911, i10, -1, "androidx.compose.material3.TextFieldColors.textColor (TextFieldDefaults.kt:2183)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7225c : z11 ? this.f7226d : i(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7223a : this.f7224b), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    @NotNull
    public final androidx.compose.runtime.r3 trailingIconColor$material3_release(boolean z10, boolean z11, @NotNull androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.k kVar, int i10) {
        kVar.startReplaceableGroup(-109504137);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventStart(-109504137, i10, -1, "androidx.compose.material3.TextFieldColors.trailingIconColor (TextFieldDefaults.kt:2053)");
        }
        androidx.compose.runtime.r3 r3VarRememberUpdatedState = androidx.compose.runtime.g3.rememberUpdatedState(androidx.compose.ui.graphics.b2.m2303boximpl(!z10 ? this.f7244v : z11 ? this.f7245w : j(FocusInteractionKt.collectIsFocusedAsState(gVar, kVar, (i10 >> 6) & 14)) ? this.f7242t : this.f7243u), kVar, 0);
        if (androidx.compose.runtime.m.isTraceInProgress()) {
            androidx.compose.runtime.m.traceEventEnd();
        }
        kVar.endReplaceableGroup();
        return r3VarRememberUpdatedState;
    }

    public TextFieldColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.c0 c0Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        this.f7223a = j10;
        this.f7224b = j11;
        this.f7225c = j12;
        this.f7226d = j13;
        this.f7227e = j14;
        this.f7228f = j15;
        this.f7229g = j16;
        this.f7230h = j17;
        this.f7231i = j18;
        this.f7232j = j19;
        this.f7233k = c0Var;
        this.f7234l = j20;
        this.f7235m = j21;
        this.f7236n = j22;
        this.f7237o = j23;
        this.f7238p = j24;
        this.f7239q = j25;
        this.f7240r = j26;
        this.f7241s = j27;
        this.f7242t = j28;
        this.f7243u = j29;
        this.f7244v = j30;
        this.f7245w = j31;
        this.f7246x = j32;
        this.f7247y = j33;
        this.f7248z = j34;
        this.A = j35;
        this.f7219B = j36;
        this.C = j37;
        this.f7220D = j38;
        this.f7221E = j39;
        this.F = j40;
        this.G = j41;
        this.f7222H = j42;
        this.I = j43;
        this.J = j44;
        this.K = j45;
        this.L = j46;
        this.M = j47;
        this.N = j48;
        this.O = j49;
        this.P = j50;
        this.Q = j51;
    }
}
