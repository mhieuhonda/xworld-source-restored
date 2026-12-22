package androidx.compose.ui.platform;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9945a = new int[2];
    protected String text;

    @Override // androidx.compose.ui.platform.f
    public abstract /* synthetic */ int[] following(int i10);

    public final int[] getRange(int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 == i11) {
            return null;
        }
        int[] iArr = this.f9945a;
        iArr[0] = i10;
        iArr[1] = i11;
        return iArr;
    }

    @NotNull
    public final String getText() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("text");
        return null;
    }

    public void initialize(@NotNull String str) {
        setText(str);
    }

    @Override // androidx.compose.ui.platform.f
    public abstract /* synthetic */ int[] preceding(int i10);

    public final void setText(@NotNull String str) {
        this.text = str;
    }
}
