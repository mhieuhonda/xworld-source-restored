package androidx.compose.ui.draw;

import androidx.compose.ui.unit.LayoutDirection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    @NotNull
    public static final l INSTANCE = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f8479a = z3.l.Companion.m6924getUnspecifiedNHjbRc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LayoutDirection f8480b = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o4.e f8481c = o4.g.Density(1.0f, 1.0f);

    @Override // androidx.compose.ui.draw.b
    @NotNull
    public o4.e getDensity() {
        return f8481c;
    }

    @Override // androidx.compose.ui.draw.b
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return f8480b;
    }

    @Override // androidx.compose.ui.draw.b
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo2216getSizeNHjbRc() {
        return f8479a;
    }
}
