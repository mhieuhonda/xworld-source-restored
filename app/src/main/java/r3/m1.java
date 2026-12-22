package r3;

import androidx.compose.ui.text.font.b0;
import androidx.compose.ui.text.font.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public static final int $stable = 0;

    @NotNull
    public static final m1 INSTANCE = new m1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.d0 f44397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.d0 f44398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.b0 f44399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.b0 f44400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.ui.text.font.b0 f44401e;

    static {
        m.a aVar = androidx.compose.ui.text.font.m.Companion;
        f44397a = aVar.getSansSerif();
        f44398b = aVar.getSansSerif();
        b0.a aVar2 = androidx.compose.ui.text.font.b0.Companion;
        f44399c = aVar2.getBold();
        f44400d = aVar2.getMedium();
        f44401e = aVar2.getNormal();
    }

    @NotNull
    public final androidx.compose.ui.text.font.d0 getBrand() {
        return f44397a;
    }

    @NotNull
    public final androidx.compose.ui.text.font.d0 getPlain() {
        return f44398b;
    }

    @NotNull
    public final androidx.compose.ui.text.font.b0 getWeightBold() {
        return f44399c;
    }

    @NotNull
    public final androidx.compose.ui.text.font.b0 getWeightMedium() {
        return f44400d;
    }

    @NotNull
    public final androidx.compose.ui.text.font.b0 getWeightRegular() {
        return f44401e;
    }
}
