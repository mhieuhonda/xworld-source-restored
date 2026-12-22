package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface p4 {

    @NotNull
    public static final a Companion = a.f8830a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8830a = new a();
    }

    @NotNull
    androidx.compose.ui.graphics.colorspace.c getColorSpace();

    /* JADX INFO: renamed from: getConfig-_sVssgQ */
    int mo2664getConfig_sVssgQ();

    boolean getHasAlpha();

    int getHeight();

    int getWidth();

    void prepareToDraw();

    void readPixels(@NotNull int[] iArr, int i10, int i11, int i12, int i13, int i14, int i15);
}
