package androidx.compose.ui.window;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecureFlagPolicy f10860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10863g;

    public j() {
        this(false, false, false, null, false, false, false, 127, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f10857a == jVar.f10857a && this.f10858b == jVar.f10858b && this.f10859c == jVar.f10859c && this.f10860d == jVar.f10860d && this.f10861e == jVar.f10861e && this.f10862f == jVar.f10862f && this.f10863g == jVar.f10863g;
    }

    public final boolean getClippingEnabled() {
        return this.f10862f;
    }

    public final boolean getDismissOnBackPress() {
        return this.f10858b;
    }

    public final boolean getDismissOnClickOutside() {
        return this.f10859c;
    }

    public final boolean getExcludeFromSystemGesture() {
        return this.f10861e;
    }

    public final boolean getFocusable() {
        return this.f10857a;
    }

    @NotNull
    public final SecureFlagPolicy getSecurePolicy() {
        return this.f10860d;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.f10863g;
    }

    public int hashCode() {
        return (((((((((((((androidx.compose.animation.f.a(this.f10858b) * 31) + androidx.compose.animation.f.a(this.f10857a)) * 31) + androidx.compose.animation.f.a(this.f10858b)) * 31) + androidx.compose.animation.f.a(this.f10859c)) * 31) + this.f10860d.hashCode()) * 31) + androidx.compose.animation.f.a(this.f10861e)) * 31) + androidx.compose.animation.f.a(this.f10862f)) * 31) + androidx.compose.animation.f.a(this.f10863g);
    }

    public j(boolean z10, boolean z11, boolean z12, @NotNull SecureFlagPolicy secureFlagPolicy, boolean z13, boolean z14, boolean z15) {
        this.f10857a = z10;
        this.f10858b = z11;
        this.f10859c = z12;
        this.f10860d = secureFlagPolicy;
        this.f10861e = z13;
        this.f10862f = z14;
        this.f10863g = z15;
    }

    public /* synthetic */ j(boolean z10, boolean z11, boolean z12, SecureFlagPolicy secureFlagPolicy, boolean z13, boolean z14, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? SecureFlagPolicy.Inherit : secureFlagPolicy, (i10 & 16) != 0 ? true : z13, (i10 & 32) != 0 ? true : z14, (i10 & 64) != 0 ? false : z15);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ j(boolean r2, boolean r3, boolean r4, androidx.compose.ui.window.SecureFlagPolicy r5, boolean r6, boolean r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 2
            r0 = 1
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L16
            androidx.compose.ui.window.SecureFlagPolicy r5 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L16:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            r6 = r0
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.j.<init>(boolean, boolean, boolean, androidx.compose.ui.window.SecureFlagPolicy, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public j(boolean z10, boolean z11, boolean z12, @NotNull SecureFlagPolicy secureFlagPolicy, boolean z13, boolean z14) {
        this(z10, z11, z12, secureFlagPolicy, z13, z14, false);
    }
}
